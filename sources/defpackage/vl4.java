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
import android.widget.TextView;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;
public final class vl4 implements fz7, o7a, mr4, u9, tsc, yp5, fq5, i80, nb4, v59, q58, d50, sd1, yb1, fna, q7, vh8, tpc, g6d, kpc {
    public final byte a;
    public Object b;

    public vl4(byte b) {
        this.a = b;
        switch (b) {
            case 14:
                this.b = new LinkedHashMap(0, 0.75f, true);
                return;
            case 28:
                this.b = new Paint();
                return;
            default:
                this.b = wu5.p();
                return;
        }
    }

    @Override
    public final void A2(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        yl4 yl4Var = (yl4) this.b;
        Handler handler = yl4Var.B0;
        bx3 bx3Var = yl4Var.C0;
        handler.removeCallbacks(bx3Var);
        TextView textView = yl4Var.H0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(bx3Var, 2000L);
    }

    @Override
    public final void B() {
        int i;
        int i2;
        wh8 wh8Var = (wh8) this.b;
        c8 c8Var = wh8Var.R;
        if (wh8Var.Z) {
            i = 2131744980;
        } else {
            i = 2131744979;
        }
        c8Var.setText(fi6.M0(i, null));
        c8 c8Var2 = wh8Var.R;
        if (wh8Var.Z) {
            i2 = 2131232229;
        } else {
            i2 = 2131232218;
        }
        c8Var2.setIcon(i2);
    }

    @Override
    public final void C(xl5 xl5Var) {
        vj2 vj2Var = ((at6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new v40(vj2Var, xl5Var, (byte) 0));
        }
    }

    @Override
    public final long D() {
        clb clbVar = ((rkb) this.b).H1;
        if (clbVar != null) {
            return clbVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override
    public final void F(float f, int i) {
        ((pd6) this.b).h(f);
    }

    @Override
    public final void F1() {
        ((at6) this.b).l1 = true;
    }

    public final byte G() {
        int read = ((u61) this.b).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override
    public final void H(Canvas canvas, u5d u5dVar) {
        Paint paint = (Paint) this.b;
        paint.setColor(u5dVar.j);
        paint.setAlpha(u5dVar.a);
        canvas.drawRect(u5dVar.b, paint);
    }

    @Override
    public final FrameLayout J() {
        return (rkb) this.b;
    }

    @Override
    public final long K() {
        whb whbVar = ((rkb) this.b).M1;
        if (whbVar == null) {
            return 0L;
        }
        return whbVar.a0 * ((float) whbVar.h0);
    }

    @Override
    public final void K1(float f) {
        uk8 uk8Var = (uk8) this.b;
        nf8.e(uk8Var.a).k("-1", f);
        uk8Var.e.setBrushSize(f);
    }

    @Override
    public final void L() {
        ((at6) this.b).n1 = true;
    }

    public final int M() {
        return ((G() & 255) << 24) | ((G() & 255) << 16) | ((G() & 255) << 8) | (G() & 255);
    }

    public final int N() {
        return ((G() & Byte.MAX_VALUE) << 21) | ((G() & Byte.MAX_VALUE) << 14) | ((G() & Byte.MAX_VALUE) << 7) | (G() & Byte.MAX_VALUE);
    }

    @Override
    public final void O() {
        s94 s94Var = ((at6) this.b).Y;
        if (s94Var != null) {
            s94Var.a.j0 = true;
        }
    }

    public final void P(long j) {
        long j2 = 0;
        while (j2 < j) {
            long skip = ((u61) this.b).skip(j - j2);
            if (skip > 0) {
                j2 += skip;
            } else {
                throw new EOFException();
            }
        }
    }

    @Override
    public final void P1(oo7 oo7Var) {
        o98 o98Var = (o98) this.b;
        if (!TextUtils.isEmpty(oo7Var.b)) {
            o98Var.Z[0].setText(oo7Var.b);
        }
        if (!TextUtils.isEmpty(oo7Var.d)) {
            o98Var.Z[1].setText(oo7Var.d);
        }
        if (!TextUtils.isEmpty(oo7Var.c)) {
            o98Var.Z[2].setText(oo7Var.c);
        }
        int i = oo7Var.n;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    o98Var.x = "female";
                    o98Var.Z[4].setText(fi6.M0(2131747211, null));
                }
            } else {
                o98Var.x = "male";
                o98Var.Z[4].setText(fi6.M0(2131747150, null));
            }
        }
        if (!TextUtils.isEmpty(oo7Var.m)) {
            String str = oo7Var.m;
            o98Var.s = str;
            String str2 = (String) o98Var.Z0.get(str);
            if (str2 != null) {
                o98Var.Z[5].setText(str2);
            }
        }
        if (!TextUtils.isEmpty(oo7Var.l)) {
            String str3 = oo7Var.l;
            o98Var.w = str3;
            String str4 = (String) o98Var.Z0.get(str3);
            if (str4 != null) {
                o98Var.Z[6].setText(str4);
            }
        }
        int i2 = oo7Var.k;
        if (i2 > 0 && oo7Var.j > 0 && oo7Var.i > 0) {
            o98Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(oo7Var.j), Integer.valueOf(oo7Var.i)));
        }
    }

    @Override
    public final long T() {
        whb whbVar = ((rkb) this.b).M1;
        if (whbVar == null) {
            return 0L;
        }
        return whbVar.Z * ((float) whbVar.h0);
    }

    @Override
    public final void W(yd1 yd1Var) {
        ((rkb) this.b).U(yd1Var);
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final void c(int i, boolean z) {
        n35 n35Var = (n35) this.b;
        if (n35Var.h2 == i) {
            return;
        }
        n35Var.k2 = true;
        n35Var.h2 = i;
        n35Var.Z1.g();
        n35Var.P1.O(true);
    }

    @Override
    public final String c1() {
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
    public final void d() {
        ei8 ei8Var = (ei8) this.b;
        ei8Var.a.d0();
        ei8Var.b.d0();
    }

    @Override
    public final void d0(long j) {
        o94 o94Var;
        clb clbVar = ((rkb) this.b).H1;
        if (clbVar != null) {
            mpc mpcVar = clbVar.e;
            if (mpcVar != null && ((o94Var = mpcVar.d) == null || !o94Var.c0())) {
                return;
            }
            clbVar.m(j);
        }
    }

    @Override
    public final void dismiss() {
        ((ej5) this.b).closeOpenMenuOverlay(true);
    }

    @Override
    public final void e(int i) {
        xo6 xo6Var;
        at6 at6Var = (at6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (xo6Var = at6Var.d1) != null) {
            xo6Var.d(i);
        }
        vj2 vj2Var = at6Var.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new be(vj2Var, i, (byte) 5));
        }
    }

    @Override
    public final void f(float f) {
        cl8 cl8Var;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        if (photoViewer.G2 == null && ((cl8Var = photoViewer.g0) == null || !cl8Var.y)) {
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
    public final void g(Object obj) {
        t9 t9Var = (t9) obj;
        fu4 fu4Var = (fu4) this.b;
        bu4 bu4Var = (bu4) fu4Var.F.pollFirst();
        if (bu4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = bu4Var.a;
        int i = bu4Var.b;
        bt4 y = fu4Var.c.y(str);
        if (y == null) {
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
            return;
        }
        y.x(i, t9Var.a, t9Var.b);
    }

    @Override
    public final void g0(e74 e74Var) {
        ((rkb) this.b).v0(e74Var);
    }

    @Override
    public final float get() {
        uk8 uk8Var = (uk8) this.b;
        e21 currentBrush = uk8Var.e.getCurrentBrush();
        int i = uk8Var.a;
        if (currentBrush == null) {
            return nf8.e(i).i;
        }
        return nf8.e(i).f("-1", currentBrush.c());
    }

    @Override
    public final CharSequence getContentDescription() {
        fp4 fp4Var = (fp4) this.b;
        float f = fp4Var.b;
        return String.valueOf(Math.round((fp4Var.a.getProgress() * (fp4Var.c - f)) + f));
    }

    @Override
    public final void h(float f) {
        nk8 nk8Var;
        nk8 nk8Var2;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        cl8 cl8Var = photoViewer.g0;
        if (cl8Var != null && cl8Var.y && (nk8Var2 = photoViewer.s3) != null) {
            int i = photoViewer.q3.h - upc.S;
            nk8Var2.O = cl8Var;
            if (nk8Var2.a0 != 0) {
                nk8Var2.a0 = 0L;
                nk8Var2.g0 = null;
                nk8Var2.f0 = null;
                nk8Var2.e0 = null;
                nk8Var2.b(-1);
            }
            if (i != 0) {
                nk8Var2.r = i;
                int i2 = ((int) (i * f)) / 5;
                if (nk8Var2.n != i2) {
                    nk8Var2.n = i2;
                }
            }
            String h0 = bm.h0((int) ((cl8Var.getVideoDuration() * f) / 1000), false, false);
            nk8Var2.E = h0;
            nk8Var2.F = (int) Math.ceil(nk8Var2.G.measureText(h0));
            nk8Var2.invalidate();
            if (nk8Var2.f != null) {
                Utilities.e.a(nk8Var2.f);
            }
            double videoDuration = (f * cl8Var.getVideoDuration()) / 1000.0d;
            nk8Var2.P = videoDuration;
            String b = cl8Var.b((int) videoDuration);
            if (b != null) {
                nk8Var2.R.e0(b, null, null, null, 0L);
            }
        } else if (photoViewer.G2 != null && (nk8Var = photoViewer.s3) != null) {
            nk8Var.e(photoViewer.S4, f, photoViewer.q3.h - upc.S);
        }
        ((PhotoViewer) this.b).l2(true);
        ((PhotoViewer) this.b).R2();
    }

    @Override
    public final boolean h0(String str, rb1 rb1Var) {
        return false;
    }

    @Override
    public final void h1() {
        ((at6) this.b).u();
    }

    @Override
    public final void j(boolean z) {
        vj2 vj2Var = ((at6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new vkc((byte) 3, vj2Var, z));
        }
    }

    @Override
    public final void k(boolean z, float f) {
        fp4 fp4Var = (fp4) this.b;
        float f2 = fp4Var.b;
        float z2 = go4.z(fp4Var.c, f2, f, f2);
        fp4Var.d = z2;
        if (z) {
            so soVar = fp4Var.e;
            soVar.getClass();
            soVar.c(null, z2);
        }
        fp4Var.invalidate();
    }

    @Override
    public final void l(boolean z) {
        clb clbVar = ((rkb) this.b).H1;
        if (clbVar != null) {
            clbVar.x(-8713, z);
        }
    }

    @Override
    public final void n(String str) {
        ((ei8) this.b).n0(str);
    }

    @Override
    public final void n2() {
        s94 s94Var = ((at6) this.b).Y;
        if (s94Var != null) {
            s94Var.a();
        }
    }

    @Override
    public final FrameLayout o() {
        return ((rkb) this.b).n1;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        gv8 gv8Var = (gv8) this.b;
        ev8 ev8Var = gv8Var.M;
        bm.r(ev8Var);
        mpc mpcVar = gv8Var.E;
        if (mpcVar != null && mpcVar.c0()) {
            bm.f3(ev8Var);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((gv8) this.b).h();
    }

    @Override
    public final void p(long j) {
        at6 at6Var = (at6) this.b;
        at6Var.o1 = true;
        vj2 vj2Var = at6Var.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new hu(vj2Var, j, (byte) 2));
        }
    }

    @Override
    public final int p0() {
        return 0;
    }

    @Override
    public final rxb q() {
        return ((rkb) this.b).h1;
    }

    @Override
    public final boolean q0() {
        ((bf8) this.b).C0();
        return true;
    }

    @Override
    public final yd1 r() {
        rkb rkbVar = (rkb) this.b;
        rkbVar.Q1 = true;
        return rkbVar.Y();
    }

    @Override
    public final boolean s(int i) {
        return false;
    }

    @Override
    public final Cursor t(Uri uri, String[] strArr, String[] strArr2) {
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

    public final String toString() {
        switch (this.a) {
            case 10:
                tmb tmbVar = tmb.e;
                StringBuffer stringBuffer = new StringBuffer("execution(");
                stringBuffer.append(((la) this.b).m());
                stringBuffer.append(")");
                return stringBuffer.toString();
            case 18:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            default:
                return super.toString();
        }
    }

    @Override
    public final void u(int i, int i2) {
        ej5 ej5Var = (ej5) this.b;
        ej5Var.V = i;
        bm.Y3(ej5Var.b);
    }

    @Override
    public final void v0(xl5 xl5Var) {
        vj2 vj2Var = ((at6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new v40(vj2Var, xl5Var, (byte) 1));
        }
    }

    @Override
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        ((pd6) this.b).h(f);
    }

    @Override
    public final yd1 x() {
        j58 j58Var = ((rkb) this.b).s0;
        for (int i = 0; i < j58Var.getChildCount(); i++) {
            if (j58Var.getChildAt(i) instanceof yd1) {
                return (yd1) j58Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override
    public final void x1(Exception exc) {
        zpd.d("MediaCodecAudioRenderer", "Audio sink error", exc);
        vj2 vj2Var = ((at6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new s40(vj2Var, exc, (byte) 1));
        }
    }

    @Override
    public final void x2(long j, int i, long j2) {
        vj2 vj2Var = ((at6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new u40(vj2Var, i, j, j2, (byte) 0));
        }
    }

    public final boolean y(android.view.MotionEvent r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vl4.y(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void A() {
    }

    @Override
    public final void E() {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void I(String str) {
    }

    @Override
    public final void a(float f) {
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
    public final void z(ArrayList arrayList) {
    }

    @Override
    public final Object mo21get() {
        return new qh6((Context) ((vw5) this.b).a);
    }

    @Override
    public final void onError(mpc mpcVar, Exception exc) {
    }

    public vl4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public vl4(byte b, boolean z) {
        this.a = b;
    }

    public vl4(Context context, Uri uri) {
        this.a = (byte) 2;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public vl4(Context context, hz4 hz4Var) {
        this.a = (byte) 4;
        this.b = new gz4(context, hz4Var);
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
