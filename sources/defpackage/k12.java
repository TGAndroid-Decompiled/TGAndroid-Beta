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
public final class k12 implements ok, re, gp3, fu5, hk6, cs6, c77, er6, y1a, an7, fj5, tm7, g93 {
    public final byte a;
    public final long b;
    public final Object c;

    public k12(long j, vc0 vc0Var) {
        this.a = (byte) 13;
        this.b = j;
        this.c = vc0Var;
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        switch (this.a) {
            case 4:
                z11 z11Var = (z11) this.c;
                long j = this.b;
                cu5 o = imageReceiver.o();
                if (z && o != null) {
                    Bitmap bitmap = o.c;
                    if (bitmap == null) {
                        Drawable drawable = o.d;
                        if (drawable instanceof BitmapDrawable) {
                            bitmap = ((BitmapDrawable) drawable).getBitmap();
                        }
                    }
                    z11Var.onComplete(new Pair(Long.valueOf(j), bitmap));
                    return;
                }
                return;
            default:
                ResultCallback resultCallback = (ResultCallback) this.c;
                long j2 = this.b;
                cu5 o2 = imageReceiver.o();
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
                        Utilities.e.b(new qg2(j2, bitmap2, (byte) 1));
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
        w22 w22Var = (w22) this.c;
        k22 k22Var = w22Var.K1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.s1;
        long j = this.b;
        if (k22Var != chatAttachAlertPhotoLayout && k22Var != w22Var.z1) {
            if (!k22Var.X(z, i, i2, j, w22Var.w0())) {
                w22Var.I4 = true;
                w22Var.dismiss();
            }
            R0 = false;
        } else {
            R0 = w22Var.R0(z, i, i2, j, w22Var.w0());
        }
        sy1 sy1Var = w22Var.p1;
        if (sy1Var != null) {
            sy1Var.f(!R0);
            w22Var.p1 = null;
        }
    }

    @Override
    public final void J(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final void a(String str) {
        sjb sjbVar = (sjb) this.c;
        mk7.w1(sjbVar.d0.a).S1().q(this.b, str, new kjb(sjbVar, (byte) 2));
    }

    @Override
    public final Object apply(Object obj) {
        vc0 vc0Var = (vc0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.b));
        String str = vc0Var.a;
        ww8 ww8Var = vc0Var.c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(xw8.a(ww8Var))}) < 1) {
            contentValues.put("backend_name", str);
            contentValues.put("priority", Integer.valueOf(xw8.a(ww8Var)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    @Override
    public final boolean b(fr6 fr6Var, boolean z) {
        nbf nbfVar = (nbf) this.c;
        if (z) {
            nbfVar.a(Long.valueOf(this.b), fr6Var);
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
                oha.B(((yk6) obj).h.K1).q0(mha.e(messageMedia, this.b, null, null, null, null, true, 0));
                return;
            default:
                String str = LaunchActivity.I1;
                oha.B(((int[]) obj)[0]).q0(mha.e(messageMedia, this.b, null, null, null, null, true, 0));
                return;
        }
    }

    @Override
    public final i93 createDataSource() {
        return new uff(((yff) this.c).h.createDataSource(), this.b);
    }

    @Override
    public final void d(TLRPC.TL_error tL_error, String str) {
        ubf ubfVar = (ubf) this.c;
        if (str == null) {
            nq3.L(tL_error);
        }
        nm.i3(new kq3(ubfVar, str), Math.max(0L, (this.b + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final TLRPC.Document g(TLRPC.Document document) {
        js6 js6Var = (js6) this.c;
        long j = this.b;
        synchronized (js6Var) {
            js6Var.e.remove(Long.valueOf(j));
        }
        return js6Var.i(j);
    }

    @Override
    public final void h(int i, ArrayList arrayList) {
        jxe jxeVar = (jxe) this.c;
        e eVar = jxeVar.b;
        int size = arrayList.size();
        int[] iArr = new int[1];
        efd efdVar = new efd();
        efdVar.updates = new y1d();
        int i2 = 0;
        while (i2 < size) {
            mk7 messagesController = eVar.getMessagesController();
            sd sdVar = new sd((byte) 10);
            long j = this.b;
            messagesController.j(j, (k2d) arrayList.get(i2), i, null, eVar, false, sdVar, null, new oh1(jxeVar, efdVar, iArr, size, arrayList, j), false);
            i2++;
            size = size;
            iArr = iArr;
            efdVar = efdVar;
        }
    }

    public final void l(long j, Bitmap bitmap) {
        v87 v87Var = ((ix9) this.c).k;
        ((iz9) v87Var.b).i.post(new oj6(v87Var, this.b + j, bitmap, (byte) 29));
    }

    @Override
    public final void n(boolean z) {
        yv1 yv1Var = ((rze) this.c).s;
        if (nu8.B(yv1Var)) {
            yv1Var.Sa(this.b, false);
        }
    }

    @Override
    public final Object o(l57 l57Var, j47 j47Var, int i) {
        try {
            return l57Var.o(j47Var, fv5.u(u07.a(j47Var.c, (Bundle) this.c)), 0, this.b);
        } catch (RuntimeException e) {
            tgg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return uph.b(e);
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
                e7a e7aVar = ((an3) obj).G0.h0;
                xo3 xo3Var = (xo3) e7aVar.B0.f(j);
                if (xo3Var != null) {
                    e7aVar.B0.l(j);
                    e7aVar.x0.remove(xo3Var);
                    e7aVar.z0.remove(xo3Var);
                    e7aVar.y0.remove(xo3Var);
                    e7aVar.f();
                    cn7.c0(e7aVar.w0).a.b(new tu(e7aVar, j, (byte) 14));
                    return;
                }
                return;
            default:
                ((el3) obj).a.getMediaDataController().S1(j);
                return;
        }
    }

    public k12(nq3 nq3Var, long j, ubf ubfVar) {
        this.a = (byte) 3;
        this.b = j;
        this.c = ubfVar;
    }

    public k12(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    private final void j(ImageReceiver imageReceiver) {
    }

    private final void k(ImageReceiver imageReceiver) {
    }

    @Override
    public final void e(k2d k2dVar) {
    }

    private final void f(int i, Drawable drawable) {
    }

    private final void i(int i, Drawable drawable) {
    }
}
