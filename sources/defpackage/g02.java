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
public final class g02 implements qk, te, qn3, xq5, rg6, jo6, f37, mn6, aw9, ui7, gg5, ni7, r73 {
    public final byte a;
    public final long b;
    public final Object c;

    public g02(long j, qc0 qc0Var) {
        this.a = (byte) 13;
        this.b = j;
        this.c = qc0Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        boolean R0;
        s12 s12Var = (s12) this.c;
        g12 g12Var = s12Var.K1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.s1;
        long j = this.b;
        if (g12Var != chatAttachAlertPhotoLayout && g12Var != s12Var.z1) {
            if (!g12Var.W(z, i, i2, j, s12Var.v0())) {
                s12Var.I4 = true;
                s12Var.dismiss();
            }
            R0 = false;
        } else {
            R0 = s12Var.R0(z, i, i2, j, s12Var.v0());
        }
        rx1 rx1Var = s12Var.p1;
        if (rx1Var != null) {
            rx1Var.f(!R0);
            s12Var.p1 = null;
        }
    }

    @Override
    public final void I(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        switch (this.a) {
            case 4:
                o11 o11Var = (o11) this.c;
                long j = this.b;
                vq5 o = imageReceiver.o();
                if (z && o != null) {
                    Bitmap bitmap = o.c;
                    if (bitmap == null) {
                        Drawable drawable = o.d;
                        if (drawable instanceof BitmapDrawable) {
                            bitmap = ((BitmapDrawable) drawable).getBitmap();
                        }
                    }
                    o11Var.onComplete(new Pair(Long.valueOf(j), bitmap));
                    return;
                }
                return;
            default:
                ResultCallback resultCallback = (ResultCallback) this.c;
                long j2 = this.b;
                vq5 o2 = imageReceiver.o();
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
                        Utilities.e.b(new df2(j2, bitmap2, (byte) 1));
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
    public final void a(String str) {
        ncb ncbVar = (ncb) this.c;
        gg7.w1(ncbVar.d0.a).S1().q(this.b, str, new fcb(ncbVar, (byte) 2));
    }

    @Override
    public final Object apply(Object obj) {
        qc0 qc0Var = (qc0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.b));
        String str = qc0Var.a;
        xr8 xr8Var = qc0Var.c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(yr8.a(xr8Var))}) < 1) {
            contentValues.put("backend_name", str);
            contentValues.put("priority", Integer.valueOf(yr8.a(xr8Var)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    @Override
    public final boolean b(nn6 nn6Var, boolean z) {
        rjf rjfVar = (rjf) this.c;
        if (z) {
            rjfVar.a(Long.valueOf(this.b), nn6Var);
            return true;
        }
        return true;
    }

    @Override
    public final void c(mfc mfcVar, int i, boolean z, int i2, long j) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 6:
                float[] fArr = FragmentContextView.Z0;
                hba.B(((hh6) obj).h.K1).q0(fba.b(mfcVar, this.b, null, null, null, null, true, 0));
                return;
            default:
                String str = LaunchActivity.I1;
                hba.B(((int[]) obj)[0]).q0(fba.b(mfcVar, this.b, null, null, null, null, true, 0));
                return;
        }
    }

    @Override
    public final t73 createDataSource() {
        return new xnf(((bof) this.c).h.createDataSource(), this.b);
    }

    @Override
    public final TLRPC.Document d(TLRPC.Document document) {
        qo6 qo6Var = (qo6) this.c;
        long j = this.b;
        synchronized (qo6Var) {
            qo6Var.e.remove(Long.valueOf(j));
        }
        return qo6Var.i(j);
    }

    @Override
    public final void f(jxb jxbVar, String str) {
        yjf yjfVar = (yjf) this.c;
        if (str == null) {
            xo3.L(jxbVar);
        }
        pm.i3(new uo3(yjfVar, str), Math.max(0L, (this.b + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final void g(int i, ArrayList arrayList) {
        aa2 aa2Var = (aa2) this.c;
        e eVar = (l6f) aa2Var.c;
        int size = arrayList.size();
        int[] iArr = new int[1];
        lnd lndVar = new lnd();
        lndVar.updates = new g8d();
        int i2 = 0;
        while (i2 < size) {
            gg7 messagesController = eVar.getMessagesController();
            ud udVar = new ud((byte) 10);
            long j = this.b;
            messagesController.j(j, (s8d) arrayList.get(i2), i, null, eVar, false, udVar, null, new zg1(aa2Var, lndVar, iArr, size, arrayList, j), false);
            i2++;
            size = size;
            iArr = iArr;
            lndVar = lndVar;
        }
    }

    public final void l(long j, Bitmap bitmap) {
        g88 g88Var = ((jr9) this.c).k;
        ((kt9) g88Var.b).i.post(new ag6(g88Var, this.b + j, bitmap, (byte) 29));
    }

    @Override
    public final Object m(n17 n17Var, l07 l07Var, int i) {
        try {
            return n17Var.o(l07Var, vr5.u(ww6.a(l07Var.c, (Bundle) this.c)), 0, this.b);
        } catch (RuntimeException e) {
            log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return hyh.b(e);
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                e1a e1aVar = ((jl3) obj).G0.h0;
                hn3 hn3Var = (hn3) e1aVar.B0.f(j);
                if (hn3Var != null) {
                    e1aVar.B0.l(j);
                    e1aVar.x0.remove(hn3Var);
                    e1aVar.z0.remove(hn3Var);
                    e1aVar.y0.remove(hn3Var);
                    e1aVar.f();
                    wi7.c0(e1aVar.w0).a.b(new uu(e1aVar, j, (byte) 14));
                    return;
                }
                return;
            default:
                ((nj3) obj).a.getMediaDataController().S1(j);
                return;
        }
    }

    @Override
    public final void s(boolean z) {
        wu1 wu1Var = ((z7f) this.c).s;
        if (qp8.B(wu1Var)) {
            wu1Var.Sa(this.b, false);
        }
    }

    @Override
    public final void t0(int i, Drawable drawable) {
        byte b = this.a;
    }

    public g02(xo3 xo3Var, long j, yjf yjfVar) {
        this.a = (byte) 3;
        this.b = j;
        this.c = yjfVar;
    }

    public g02(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    private final void j(ImageReceiver imageReceiver) {
    }

    private final void k(ImageReceiver imageReceiver) {
    }

    @Override
    public final void e(s8d s8dVar) {
    }

    private final void h(int i, Drawable drawable) {
    }

    private final void i(int i, Drawable drawable) {
    }
}
