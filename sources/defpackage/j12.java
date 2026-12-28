package defpackage;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Pair;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.LaunchActivity;
public final class j12 implements ok, re, fp3, du5, mj6, u57, jq6, f0a, vl7, dj5, ol7, f93 {
    public final byte a;
    public final long b;
    public final Object c;

    public j12(long j, vc0 vc0Var) {
        this.a = (byte) 12;
        this.b = j;
        this.c = vc0Var;
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        switch (this.a) {
            case 4:
                y11 y11Var = (y11) this.c;
                long j = this.b;
                au5 o = imageReceiver.o();
                if (z && o != null) {
                    Bitmap bitmap = o.c;
                    if (bitmap == null) {
                        Drawable drawable = o.d;
                        if (drawable instanceof BitmapDrawable) {
                            bitmap = ((BitmapDrawable) drawable).getBitmap();
                        }
                    }
                    y11Var.onComplete(new Pair(Long.valueOf(j), bitmap));
                    return;
                }
                return;
            default:
                ResultCallback resultCallback = (ResultCallback) this.c;
                long j2 = this.b;
                au5 o2 = imageReceiver.o();
                if (z && o2 != null && !o2.c.isRecycled()) {
                    Bitmap bitmap2 = o2.c;
                    if (bitmap2 == null) {
                        Drawable drawable2 = o2.d;
                        if (drawable2 instanceof BitmapDrawable) {
                            bitmap2 = ((BitmapDrawable) drawable2).getBitmap();
                        }
                    }
                    if (bitmap2 != null) {
                        if (resultCallback != null) {
                            resultCallback.onComplete(new Pair(Long.valueOf(j2), bitmap2));
                        }
                        Utilities.e.b(new pg2(j2, bitmap2, (byte) 1));
                        return;
                    } else if (resultCallback != null) {
                        resultCallback.onComplete(null);
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        boolean R0;
        v22 v22Var = (v22) this.c;
        j22 j22Var = v22Var.K1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = v22Var.s1;
        long j = this.b;
        if (j22Var != chatAttachAlertPhotoLayout && j22Var != v22Var.z1) {
            if (!j22Var.W(z, i, i2, j, v22Var.w0())) {
                v22Var.I4 = true;
                v22Var.dismiss();
            }
            R0 = false;
        } else {
            R0 = v22Var.R0(z, i, i2, j, v22Var.w0());
        }
        ry1 ry1Var = v22Var.p1;
        if (ry1Var != null) {
            ry1Var.f(!R0);
            v22Var.p1 = null;
        }
    }

    @Override
    public final void J(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final void a(String str) {
        xhb xhbVar = (xhb) this.c;
        gj7.w1(xhbVar.d0.a).S1().q(this.b, str, new phb(xhbVar, (byte) 2));
    }

    @Override
    public final Object apply(Object obj) {
        vc0 vc0Var = (vc0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.b));
        String str = vc0Var.a;
        dv8 dv8Var = vc0Var.c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(ev8.a(dv8Var))}) < 1) {
            contentValues.put("backend_name", str);
            contentValues.put("priority", Integer.valueOf(ev8.a(dv8Var)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    @Override
    public final boolean b(kq6 kq6Var, boolean z) {
        w7f w7fVar = (w7f) this.c;
        if (z) {
            w7fVar.a(Long.valueOf(this.b), kq6Var);
            return true;
        }
        return true;
    }

    @Override
    public final void c(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 6:
                float[] fArr = FragmentContextView.Z0;
                vfa.B(((dk6) obj).h.K1).q0(tfa.e(messageMedia, this.b, null, null, null, null, true, 0));
                return;
            default:
                String str = LaunchActivity.I1;
                vfa.B(((int[]) obj)[0]).q0(tfa.e(messageMedia, this.b, null, null, null, null, true, 0));
                return;
        }
    }

    @Override
    public final h93 createDataSource() {
        return new ybf(((ccf) this.c).h.createDataSource(), this.b);
    }

    @Override
    public final void d(TLRPC.TL_error tL_error, String str) {
        d8f d8fVar = (d8f) this.c;
        if (str == null) {
            mq3.J(tL_error);
        }
        nm.i3(new jq3(d8fVar, str), Math.max(0L, (this.b + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final void g(int i, ArrayList arrayList) {
        gue gueVar = (gue) this.c;
        e eVar = gueVar.b;
        int size = arrayList.size();
        int[] iArr = new int[1];
        kcd kcdVar = new kcd();
        kcdVar.updates = new ezc();
        int i2 = 0;
        while (i2 < size) {
            gj7 messagesController = eVar.getMessagesController();
            sd sdVar = new sd((byte) 10);
            long j = this.b;
            messagesController.j(j, (qzc) arrayList.get(i2), i, null, eVar, false, sdVar, null, new nh1(gueVar, kcdVar, iArr, size, arrayList, j), false);
            i2++;
            size = size;
            iArr = iArr;
            kcdVar = kcdVar;
        }
    }

    @Override
    public final Object h(d47 d47Var, c37 c37Var, int i) {
        try {
            return d47Var.o(c37Var, dv5.u(nz6.a(c37Var.c, (Bundle) this.c)), 0, this.b);
        } catch (RuntimeException e) {
            cdg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return bmh.b(e);
        }
    }

    public final void l(long j, Bitmap bitmap) {
        p77 p77Var = ((ov9) this.c).k;
        ((ox9) p77Var.b).i.post(new ti6(p77Var, this.b + j, bitmap, (byte) 28));
    }

    @Override
    public final void n(boolean z) {
        yv1 yv1Var = ((nwe) this.c).s;
        if (vs8.B(yv1Var)) {
            yv1Var.Sa(this.b, false);
        }
    }

    @Override
    public final void p(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                i5a i5aVar = ((zm3) obj).G0.h0;
                wo3 wo3Var = (wo3) i5aVar.B0.f(j);
                if (wo3Var != null) {
                    i5aVar.B0.l(j);
                    i5aVar.x0.remove(wo3Var);
                    i5aVar.z0.remove(wo3Var);
                    i5aVar.y0.remove(wo3Var);
                    i5aVar.f();
                    xl7.b0(i5aVar.w0).a.b(new tu(i5aVar, j, (byte) 14));
                    return;
                }
                return;
            default:
                ((dl3) obj).a.getMediaDataController().S1(j);
                return;
        }
    }

    public j12(mq3 mq3Var, long j, d8f d8fVar) {
        this.a = (byte) 3;
        this.b = j;
        this.c = d8fVar;
    }

    public j12(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    private final void j(ImageReceiver imageReceiver) {
    }

    private final void k(ImageReceiver imageReceiver) {
    }

    @Override
    public final void e(qzc qzcVar) {
    }

    private final void f(int i, Drawable drawable) {
    }

    private final void i(int i, Drawable drawable) {
    }
}
