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
public final class e32 implements bl, ve, gs3, tz5, tp6, tx6, rc7, rw6, u9a, ys7, po5, rs7, cc3 {
    public final byte a;
    public final long b;
    public final Object c;

    public e32(long j, ld0 ld0Var) {
        this.a = (byte) 13;
        this.b = j;
        this.c = ld0Var;
    }

    @Override
    public final void D(int i, int i2, boolean z) {
        boolean R0;
        t42 t42Var = (t42) this.c;
        h42 h42Var = t42Var.K1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = t42Var.s1;
        long j = this.b;
        if (h42Var != chatAttachAlertPhotoLayout && h42Var != t42Var.z1) {
            if (!h42Var.W(z, i, i2, j, t42Var.w0())) {
                t42Var.I4 = true;
                t42Var.dismiss();
            }
            R0 = false;
        } else {
            R0 = t42Var.R0(z, i, i2, j, t42Var.w0());
        }
        m02 m02Var = t42Var.p1;
        if (m02Var != null) {
            m02Var.f(!R0);
            t42Var.p1 = null;
        }
    }

    @Override
    public final void N(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final void a(String str) {
        ktb ktbVar = (ktb) this.c;
        kq7.w1(ktbVar.d0.a).S1().q(this.b, str, new ctb(ktbVar, (byte) 2));
    }

    @Override
    public final Object apply(Object obj) {
        ld0 ld0Var = (ld0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.b));
        String str = ld0Var.a;
        q39 q39Var = ld0Var.c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(r39.a(q39Var))}) < 1) {
            contentValues.put("backend_name", str);
            contentValues.put("priority", Integer.valueOf(r39.a(q39Var)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 6:
                float[] fArr = FragmentContextView.Z0;
                wpa.B(((kq6) obj).h.K1).q0(upa.d(messageMedia, this.b, null, null, null, null, true, 0));
                return;
            default:
                String str = LaunchActivity.I1;
                wpa.B(((int[]) obj)[0]).q0(upa.d(messageMedia, this.b, null, null, null, null, true, 0));
                return;
        }
    }

    @Override
    public final boolean c(sw6 sw6Var, boolean z) {
        jhe jheVar = (jhe) this.c;
        if (z) {
            jheVar.a(Long.valueOf(this.b), sw6Var);
            return true;
        }
        return true;
    }

    @Override
    public final ec3 createDataSource() {
        return new nle(((rle) this.c).h.createDataSource(), this.b);
    }

    @Override
    public final void d(TLRPC.TL_error tL_error, String str) {
        qhe qheVar = (qhe) this.c;
        if (str == null) {
            nt3.K(tL_error);
        }
        an.i3(new kt3(qheVar, str), Math.max(0L, (this.b + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final TLRPC.Document f(TLRPC.Document document) {
        ay6 ay6Var = (ay6) this.c;
        long j = this.b;
        synchronized (ay6Var) {
            ay6Var.e.remove(Long.valueOf(j));
        }
        return ay6Var.i(j);
    }

    @Override
    public final void h(int i, ArrayList arrayList) {
        g3e g3eVar = (g3e) this.c;
        e eVar = g3eVar.b;
        int size = arrayList.size();
        int[] iArr = new int[1];
        kmc kmcVar = new kmc();
        kmcVar.updates = new TLRPC.TL_updates();
        int i2 = 0;
        while (i2 < size) {
            kq7 messagesController = eVar.getMessagesController();
            wd wdVar = new wd((byte) 10);
            long j = this.b;
            messagesController.j(j, (TLRPC.User) arrayList.get(i2), i, null, eVar, false, wdVar, null, new aj1(g3eVar, kmcVar, iArr, size, arrayList, j), false);
            i2++;
            size = size;
            iArr = iArr;
            kmcVar = kmcVar;
        }
    }

    @Override
    public final Object l(ab7 ab7Var, z97 z97Var, int i) {
        try {
            return ab7Var.o(z97Var, t06.u(l67.a(z97Var.c, (Bundle) this.c)), 0, this.b);
        } catch (RuntimeException e) {
            rmf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return kvg.b(e);
        }
    }

    public final void m(long j, Bitmap bitmap) {
        qs8 qs8Var = ((w4a) this.c).k;
        ((y6a) qs8Var.b).i.post(new zo6(qs8Var, this.b + j, bitmap, (byte) 28));
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                dfa dfaVar = ((zp3) obj).G0.h0;
                xr3 xr3Var = (xr3) dfaVar.B0.f(j);
                if (xr3Var != null) {
                    dfaVar.B0.l(j);
                    dfaVar.x0.remove(xr3Var);
                    dfaVar.z0.remove(xr3Var);
                    dfaVar.y0.remove(xr3Var);
                    dfaVar.f();
                    at7.b0(dfaVar.w0).a.b(new hv(dfaVar, j, (byte) 14));
                    return;
                }
                return;
            default:
                ((ip3) obj).a.getMediaDataController().S1(j);
                return;
        }
    }

    @Override
    public final void p(boolean z) {
        rx1 rx1Var = ((m5e) this.c).s;
        if (g19.B(rx1Var)) {
            rx1Var.Sa(this.b, false);
        }
    }

    @Override
    public final void v(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        switch (this.a) {
            case 4:
                a31 a31Var = (a31) this.c;
                long j = this.b;
                qz5 o = imageReceiver.o();
                if (z && o != null) {
                    Bitmap bitmap = o.c;
                    if (bitmap == null) {
                        Drawable drawable = o.d;
                        if (drawable instanceof BitmapDrawable) {
                            bitmap = ((BitmapDrawable) drawable).getBitmap();
                        }
                    }
                    a31Var.onComplete(new Pair(Long.valueOf(j), bitmap));
                    return;
                }
                return;
            default:
                ResultCallback resultCallback = (ResultCallback) this.c;
                long j2 = this.b;
                qz5 o2 = imageReceiver.o();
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
                        Utilities.e.b(new bj2(j2, bitmap2, (byte) 1));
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

    public e32(nt3 nt3Var, long j, qhe qheVar) {
        this.a = (byte) 3;
        this.b = j;
        this.c = qheVar;
    }

    public e32(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    private final void j(ImageReceiver imageReceiver) {
    }

    private final void k(ImageReceiver imageReceiver) {
    }

    @Override
    public final void g(TLRPC.User user) {
    }

    private final void e(int i, Drawable drawable) {
    }

    private final void i(int i, Drawable drawable) {
    }
}
