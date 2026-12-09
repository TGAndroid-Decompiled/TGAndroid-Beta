package defpackage;

import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.widget.FrameLayout;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;
public final class so4 implements q6a, br4, t9, krc, ep5, lp5, h80, ab4, e59, a58, c50, pd1, vb1, cma, q7, dh8, koc, x4d, boc, jqa {
    public final byte a;
    public Object b;

    public so4(byte b) {
        this.a = b;
        switch (b) {
            case 13:
                this.b = new LinkedHashMap(0, 0.75f, true);
                return;
            case 27:
                this.b = new Paint();
                return;
            default:
                this.b = cu5.p();
                return;
        }
    }

    @Override
    public final long A() {
        vjb vjbVar = ((kjb) this.b).G1;
        if (vjbVar != null) {
            return vjbVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override
    public final void C0() {
        f94 f94Var = ((gs6) this.b).Y;
        if (f94Var != null) {
            f94Var.a();
        }
    }

    @Override
    public final void D(float f, int i) {
        ((uc6) this.b).h(f);
    }

    @Override
    public final void E() {
        ((gs6) this.b).n1 = true;
    }

    @Override
    public final boolean F() {
        ((ie8) this.b).C0();
        return true;
    }

    @Override
    public final void G(Canvas canvas, l4d l4dVar) {
        Paint paint = (Paint) this.b;
        paint.setColor(l4dVar.j);
        paint.setAlpha(l4dVar.a);
        canvas.drawRect(l4dVar.b, paint);
    }

    @Override
    public final void H() {
        f94 f94Var = ((gs6) this.b).Y;
        if (f94Var != null) {
            f94Var.a.j0 = true;
        }
    }

    public final boolean I(android.view.MotionEvent r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.so4.I(android.view.MotionEvent):boolean");
    }

    @Override
    public final FrameLayout J() {
        return (kjb) this.b;
    }

    @Override
    public final void J0(long j, int i, long j2) {
        jj2 jj2Var = ((gs6) this.b).b1;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new t40(jj2Var, i, j, j2, (byte) 0));
        }
    }

    public final byte K() {
        int read = ((r61) this.b).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override
    public final boolean L(String str, ob1 ob1Var) {
        return false;
    }

    @Override
    public final long M() {
        pgb pgbVar = ((kjb) this.b).L1;
        if (pgbVar == null) {
            return 0L;
        }
        return pgbVar.a0 * ((float) pgbVar.h0);
    }

    @Override
    public final long O() {
        pgb pgbVar = ((kjb) this.b).L1;
        if (pgbVar == null) {
            return 0L;
        }
        return pgbVar.Z * ((float) pgbVar.h0);
    }

    @Override
    public final void P(vd1 vd1Var) {
        ((kjb) this.b).U(vd1Var);
    }

    @Override
    public final void Q(float f) {
        dk8 dk8Var = (dk8) this.b;
        ue8.e(dk8Var.a).k("-1", f);
        dk8Var.e.setBrushSize(f);
    }

    @Override
    public final void R(dl5 dl5Var) {
        jj2 jj2Var = ((gs6) this.b).b1;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new u40(jj2Var, dl5Var, (byte) 1));
        }
    }

    public final int S() {
        return ((K() & 255) << 24) | ((K() & 255) << 16) | ((K() & 255) << 8) | (K() & 255);
    }

    @Override
    public final void T(long j) {
        b94 b94Var;
        vjb vjbVar = ((kjb) this.b).G1;
        if (vjbVar != null) {
            doc docVar = vjbVar.e;
            if (docVar != null && ((b94Var = docVar.d) == null || !b94Var.c0())) {
                return;
            }
            vjbVar.m(j);
        }
    }

    public final int U() {
        return ((K() & Byte.MAX_VALUE) << 21) | ((K() & Byte.MAX_VALUE) << 14) | ((K() & Byte.MAX_VALUE) << 7) | (K() & Byte.MAX_VALUE);
    }

    @Override
    public final void V(r64 r64Var) {
        ((kjb) this.b).v0(r64Var);
    }

    @Override
    public final void X() {
        int i;
        int i2;
        eh8 eh8Var = (eh8) this.b;
        c8 c8Var = eh8Var.R;
        if (eh8Var.Z) {
            i = 2131745010;
        } else {
            i = 2131745009;
        }
        c8Var.setText(kh6.M0(i, null));
        c8 c8Var2 = eh8Var.R;
        if (eh8Var.Z) {
            i2 = 2131232229;
        } else {
            i2 = 2131232218;
        }
        c8Var2.setIcon(i2);
    }

    public final void Y(long j) {
        long j2 = 0;
        while (j2 < j) {
            long skip = ((r61) this.b).skip(j - j2);
            if (skip > 0) {
                j2 += skip;
            } else {
                throw new EOFException();
            }
        }
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final void c(int i, boolean z) {
        a35 a35Var = (a35) this.b;
        if (a35Var.h2 == i) {
            return;
        }
        a35Var.h2 = i;
        a35Var.Z1.g();
        a35Var.P1.O(true);
    }

    @Override
    public final String c0() {
        return null;
    }

    @Override
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            if (contentProviderClient instanceof AutoCloseable) {
                contentProviderClient.close();
            } else if (contentProviderClient instanceof ExecutorService) {
                a3.h((ExecutorService) contentProviderClient);
            } else {
                contentProviderClient.release();
            }
        }
    }

    @Override
    public final void d(int i) {
        co6 co6Var;
        gs6 gs6Var = (gs6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (co6Var = gs6Var.d1) != null) {
            co6Var.d(i);
        }
        jj2 jj2Var = gs6Var.b1;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new be(jj2Var, i, (byte) 5));
        }
    }

    @Override
    public final void dismiss() {
        ((ki5) this.b).x.d(true);
    }

    @Override
    public final void e() {
        mh8 mh8Var = (mh8) this.b;
        mh8Var.a.c0();
        mh8Var.b.c0();
    }

    @Override
    public final void f(float f) {
        lk8 lk8Var;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        if (photoViewer.G2 == null && ((lk8Var = photoViewer.g0) == null || !lk8Var.y)) {
            return;
        }
        if (!photoViewer.I8 && photoViewer.Y7.getVisibility() == 0) {
            f = ((photoViewer.Z7.getRightProgress() - photoViewer.Z7.getLeftProgress()) * f) + photoViewer.Z7.getLeftProgress();
        }
        long z0 = photoViewer.z0();
        if (z0 == -9223372036854775807L) {
            photoViewer.a3 = f;
        } else {
            photoViewer.C1((int) (f * ((float) z0)));
        }
        photoViewer.l2(false);
        photoViewer.u3 = false;
    }

    @Override
    public final void f0() {
        ((gs6) this.b).u();
    }

    @Override
    public final void g(float f) {
        wj8 wj8Var;
        wj8 wj8Var2;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        lk8 lk8Var = photoViewer.g0;
        if (lk8Var != null && lk8Var.y && (wj8Var2 = photoViewer.s3) != null) {
            int i = photoViewer.q3.h - loc.S;
            wj8Var2.O = lk8Var;
            if (wj8Var2.a0 != 0) {
                wj8Var2.a0 = 0L;
                wj8Var2.g0 = null;
                wj8Var2.f0 = null;
                wj8Var2.e0 = null;
                wj8Var2.b(-1);
            }
            if (i != 0) {
                wj8Var2.r = i;
                int i2 = ((int) (i * f)) / 5;
                if (wj8Var2.n != i2) {
                    wj8Var2.n = i2;
                }
            }
            String h0 = bm.h0((int) ((lk8Var.getVideoDuration() * f) / 1000), false, false);
            wj8Var2.E = h0;
            wj8Var2.F = (int) Math.ceil(wj8Var2.G.measureText(h0));
            wj8Var2.invalidate();
            if (wj8Var2.f != null) {
                Utilities.e.a(wj8Var2.f);
            }
            double videoDuration = (f * lk8Var.getVideoDuration()) / 1000.0d;
            wj8Var2.P = videoDuration;
            String b = lk8Var.b((int) videoDuration);
            if (b != null) {
                wj8Var2.R.e0(b, null, null, null, 0L);
            }
        } else if (photoViewer.G2 != null && (wj8Var = photoViewer.s3) != null) {
            wj8Var.e(photoViewer.S4, f, photoViewer.q3.h - loc.S);
        }
        ((PhotoViewer) this.b).l2(true);
        ((PhotoViewer) this.b).R2();
    }

    @Override
    public final float get() {
        dk8 dk8Var = (dk8) this.b;
        e21 currentBrush = dk8Var.e.getCurrentBrush();
        int i = dk8Var.a;
        if (currentBrush == null) {
            return ue8.e(i).i;
        }
        return ue8.e(i).f("-1", currentBrush.c());
    }

    @Override
    public final CharSequence getContentDescription() {
        to4 to4Var = (to4) this.b;
        float f = to4Var.b;
        return String.valueOf(Math.round((to4Var.a.getProgress() * (to4Var.c - f)) + f));
    }

    @Override
    public final void h(boolean z) {
        jj2 jj2Var = ((gs6) this.b).b1;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new mjc((byte) 3, jj2Var, z));
        }
    }

    @Override
    public final int i0() {
        return 0;
    }

    @Override
    public final void j(boolean z) {
        vjb vjbVar = ((kjb) this.b).G1;
        if (vjbVar != null) {
            vjbVar.x(-8713, z);
        }
    }

    @Override
    public final FrameLayout k() {
        return ((kjb) this.b).m1;
    }

    @Override
    public final void l(int i, int i2) {
        ki5 ki5Var = (ki5) this.b;
        ki5Var.X = i;
        bm.Y3(ki5Var.b);
    }

    @Override
    public final void m(long j) {
        gs6 gs6Var = (gs6) this.b;
        gs6Var.o1 = true;
        jj2 jj2Var = gs6Var.b1;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new gu(jj2Var, j, (byte) 2));
        }
    }

    @Override
    public final void n(boolean z, float f) {
        to4 to4Var = (to4) this.b;
        float f2 = to4Var.b;
        float A = bh4.A(to4Var.c, f2, f, f2);
        to4Var.d = A;
        if (z) {
            ro roVar = to4Var.e;
            roVar.getClass();
            roVar.c(null, A);
        }
        to4Var.invalidate();
    }

    @Override
    public final void n0(Exception exc) {
        ood.d("MediaCodecAudioRenderer", "Audio sink error", exc);
        jj2 jj2Var = ((gs6) this.b).b1;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new r40(jj2Var, exc, (byte) 1));
        }
    }

    @Override
    public final iwb o() {
        return ((kjb) this.b).g1;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        pu8 pu8Var = (pu8) this.b;
        ou8 ou8Var = pu8Var.M;
        bm.r(ou8Var);
        doc docVar = pu8Var.E;
        if (docVar != null && docVar.c0()) {
            bm.f3(ou8Var);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((pu8) this.b).h();
    }

    @Override
    public final vd1 p() {
        kjb kjbVar = (kjb) this.b;
        kjbVar.P1 = true;
        return kjbVar.Y();
    }

    @Override
    public final void q(Object obj) {
        s9 s9Var = (s9) obj;
        ut4 ut4Var = (ut4) this.b;
        qt4 qt4Var = (qt4) ut4Var.F.pollFirst();
        if (qt4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = qt4Var.a;
        int i = qt4Var.b;
        qs4 x = ut4Var.c.x(str);
        if (x == null) {
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
            return;
        }
        x.x(i, s9Var.a, s9Var.b);
    }

    @Override
    public final void r0() {
        ((gs6) this.b).l1 = true;
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        ((uc6) this.b).h(f);
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                mlb mlbVar = mlb.e;
                StringBuffer stringBuffer = new StringBuffer("execution(");
                stringBuffer.append(((ka) this.b).m());
                stringBuffer.append(")");
                return stringBuffer.toString();
            case 17:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            default:
                return super.toString();
        }
    }

    @Override
    public final void u(String str) {
        ((mh8) this.b).m0(str);
    }

    @Override
    public final vd1 v() {
        s48 s48Var = ((kjb) this.b).r0;
        for (int i = 0; i < s48Var.getChildCount(); i++) {
            if (s48Var.getChildAt(i) instanceof vd1) {
                return (vd1) s48Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override
    public final void w0(eo7 eo7Var) {
        w88 w88Var = (w88) this.b;
        if (!TextUtils.isEmpty(eo7Var.b)) {
            w88Var.Z[0].setText(eo7Var.b);
        }
        if (!TextUtils.isEmpty(eo7Var.d)) {
            w88Var.Z[1].setText(eo7Var.d);
        }
        if (!TextUtils.isEmpty(eo7Var.c)) {
            w88Var.Z[2].setText(eo7Var.c);
        }
        int i = eo7Var.n;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    w88Var.x = "female";
                    w88Var.Z[4].setText(kh6.M0(2131747235, null));
                }
            } else {
                w88Var.x = "male";
                w88Var.Z[4].setText(kh6.M0(2131747174, null));
            }
        }
        if (!TextUtils.isEmpty(eo7Var.m)) {
            String str = eo7Var.m;
            w88Var.s = str;
            String str2 = (String) w88Var.Z0.get(str);
            if (str2 != null) {
                w88Var.Z[5].setText(str2);
            }
        }
        if (!TextUtils.isEmpty(eo7Var.l)) {
            String str3 = eo7Var.l;
            w88Var.w = str3;
            String str4 = (String) w88Var.Z0.get(str3);
            if (str4 != null) {
                w88Var.Z[6].setText(str4);
            }
        }
        int i2 = eo7Var.k;
        if (i2 > 0 && eo7Var.j > 0 && eo7Var.i > 0) {
            w88Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(eo7Var.j), Integer.valueOf(eo7Var.i)));
        }
    }

    @Override
    public final Cursor x(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient == null) {
            return null;
        }
        try {
            return contentProviderClient.query(uri, strArr, "query = ?", strArr2, null, null);
        } catch (RemoteException e) {
            Log.w("FontsProvider", "Unable to query the content provider", e);
            return null;
        }
    }

    @Override
    public final void y(dl5 dl5Var) {
        jj2 jj2Var = ((gs6) this.b).b1;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new u40(jj2Var, dl5Var, (byte) 0));
        }
    }

    @Override
    public final boolean z(int i) {
        return false;
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void B() {
    }

    @Override
    public final void C(String str) {
    }

    @Override
    public final void N(ArrayList arrayList) {
    }

    @Override
    public final void W() {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void onRenderedFirstFrame(ok okVar) {
    }

    @Override
    public final void onSeekFinished(ok okVar) {
    }

    @Override
    public final void onSeekStarted(ok okVar) {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final Object mo9get() {
        return new vg6((Context) ((bw5) this.b).a);
    }

    public so4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public so4(byte b, boolean z) {
        this.a = b;
    }

    public so4(Context context, Uri uri) {
        this.a = (byte) 1;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public so4(Context context, vy4 vy4Var) {
        this.a = (byte) 3;
        this.b = new uy4(context, vy4Var);
    }

    @Override
    public final void onError(doc docVar, Exception exc) {
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
