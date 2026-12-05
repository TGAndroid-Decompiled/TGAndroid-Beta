package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class qj4 implements kd9, gmc, kqc, un5, bo5, x70, sa4, k39, l38, s40, fd1, lb1, vka, p7, rf8, inc, v3d, zmc {
    public final byte a;
    public Object b;

    public qj4(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = rs5.p();
                return;
            case 13:
                this.b = new LinkedHashMap(0, 0.75f, true);
                return;
            case 27:
                this.b = new Paint();
                return;
            default:
                this.b = new su4(5, 1.0f, false, (byte) 0);
                return;
        }
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        ((kb6) this.b).h(f);
    }

    @Override
    public final long B() {
        qib qibVar = ((fib) this.b).a2;
        if (qibVar != null) {
            return qibVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override
    public final boolean C(String str, eb1 eb1Var) {
        return false;
    }

    @Override
    public final void D(Canvas canvas, j3d j3dVar) {
        Paint paint = (Paint) this.b;
        paint.setColor(j3dVar.j);
        paint.setAlpha(j3dVar.a);
        canvas.drawRect(j3dVar.b, paint);
    }

    @Override
    public final boolean E() {
        ((wc8) this.b).K0();
        return true;
    }

    @Override
    public final FrameLayout F() {
        return (fib) this.b;
    }

    @Override
    public final long G() {
        lfb lfbVar = ((fib) this.b).f2;
        if (lfbVar == null) {
            return 0L;
        }
        return lfbVar.a0 * ((float) lfbVar.h0);
    }

    @Override
    public final long H() {
        lfb lfbVar = ((fib) this.b).f2;
        if (lfbVar == null) {
            return 0L;
        }
        return lfbVar.Z * ((float) lfbVar.h0);
    }

    @Override
    public final void I(tj5 tj5Var) {
        aj2 aj2Var = ((vq6) this.b).b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new k40(aj2Var, tj5Var, (byte) 1));
        }
    }

    @Override
    public final void J(float f, int i) {
        ((kb6) this.b).h(f);
    }

    @Override
    public final void L() {
        switch (this.a) {
            case 7:
                return;
            default:
                ((ProfileActivity) this.b).presentFragment(new u70());
                dismiss();
                return;
        }
    }

    @Override
    public final void M(ld1 ld1Var) {
        ((fib) this.b).c0(ld1Var);
    }

    @Override
    public final void N(float f) {
        qi8 qi8Var = (qi8) this.b;
        id8.e(qi8Var.a).k("-1", f);
        qi8Var.e.setBrushSize(f);
    }

    @Override
    public final void O(long j) {
        t84 t84Var;
        qib qibVar = ((fib) this.b).a2;
        if (qibVar != null) {
            bnc bncVar = qibVar.e;
            if (bncVar != null && ((t84Var = bncVar.d) == null || !t84Var.c0())) {
                return;
            }
            qibVar.m(j);
        }
    }

    @Override
    public final void P(j64 j64Var) {
        ((fib) this.b).D0(j64Var);
    }

    public final void Q() {
        ((ks4) this.b).d.R();
    }

    public final byte R() {
        int read = ((h61) this.b).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    public final int S() {
        return ((R() & 255) << 24) | ((R() & 255) << 16) | ((R() & 255) << 8) | (R() & 255);
    }

    public final int T() {
        return ((R() & Byte.MAX_VALUE) << 21) | ((R() & Byte.MAX_VALUE) << 14) | ((R() & Byte.MAX_VALUE) << 7) | (R() & Byte.MAX_VALUE);
    }

    @Override
    public final String V() {
        return null;
    }

    @Override
    public final void W() {
        ((vq6) this.b).u();
    }

    public final void Y(long j) {
        long j2 = 0;
        while (j2 < j) {
            long skip = ((h61) this.b).skip(j - j2);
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
        q15 q15Var = (q15) this.b;
        if (q15Var.h2 == i) {
            return;
        }
        q15Var.h2 = i;
        q15Var.Z1.g();
        q15Var.P1.O(true);
    }

    @Override
    public final void d0(Exception exc) {
        qnd.d("MediaCodecAudioRenderer", "Audio sink error", exc);
        aj2 aj2Var = ((vq6) this.b).b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new h40(aj2Var, exc, (byte) 1));
        }
    }

    @Override
    public final void dismiss() {
        switch (this.a) {
            case 7:
                ((ah5) this.b).x.d(true);
                return;
            default:
                ((ProfileActivity) this.b).T0.U(null, null);
                return;
        }
    }

    @Override
    public final void e(int i) {
        rm6 rm6Var;
        vq6 vq6Var = (vq6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (rm6Var = vq6Var.d1) != null) {
            rm6Var.d(i);
        }
        aj2 aj2Var = vq6Var.b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new he(aj2Var, i, (byte) 4));
        }
    }

    @Override
    public final boolean mo11f(float f, float f2, int i, View view) {
        ek4 ek4Var = (ek4) this.b;
        if (view instanceof vla) {
            ek4Var.f(((vla) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof yla) {
            ek4Var.f(((yla) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof qla) {
            ek4Var.f(((qla) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof sy2) {
            ek4Var.f(((sy2) view).getMessageObject(), view, 0);
            return true;
        } else {
            if (view instanceof mh3) {
                if (!ek4Var.p0.A0()) {
                    mh3 mh3Var = (mh3) view;
                    if (mh3Var.Z(f)) {
                        ek4Var.j0.C(mh3Var);
                        return true;
                    }
                }
                ek4Var.f(((mh3) view).getMessage(), view, 0);
            }
            return true;
        }
    }

    @Override
    public final void f0() {
        ((vq6) this.b).l1 = true;
    }

    @Override
    public final void f2() {
        int i;
        int i2;
        sf8 sf8Var = (sf8) this.b;
        b8 b8Var = sf8Var.R;
        if (sf8Var.Z) {
            i = 2131745018;
        } else {
            i = 2131745017;
        }
        b8Var.setText(ag6.M0(i, null));
        b8 b8Var2 = sf8Var.R;
        if (sf8Var.Z) {
            i2 = 2131232227;
        } else {
            i2 = 2131232216;
        }
        b8Var2.setIcon(i2);
    }

    @Override
    public final void g(float f) {
        xi8 xi8Var;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        if (photoViewer.G2 == null && ((xi8Var = photoViewer.g0) == null || !xi8Var.y)) {
            return;
        }
        if (!photoViewer.H8 && photoViewer.X7.getVisibility() == 0) {
            f = ((photoViewer.Y7.getRightProgress() - photoViewer.Y7.getLeftProgress()) * f) + photoViewer.Y7.getLeftProgress();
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
    public final float get() {
        qi8 qi8Var = (qi8) this.b;
        u11 currentBrush = qi8Var.e.getCurrentBrush();
        int i = qi8Var.a;
        if (currentBrush == null) {
            return id8.e(i).i;
        }
        return id8.e(i).f("-1", currentBrush.c());
    }

    @Override
    public final void h(float f) {
        ji8 ji8Var;
        ji8 ji8Var2;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        xi8 xi8Var = photoViewer.g0;
        if (xi8Var != null && xi8Var.y && (ji8Var2 = photoViewer.s3) != null) {
            int i = photoViewer.q3.h - jnc.S;
            ji8Var2.O = xi8Var;
            if (ji8Var2.a0 != 0) {
                ji8Var2.a0 = 0L;
                ji8Var2.g0 = null;
                ji8Var2.f0 = null;
                ji8Var2.e0 = null;
                ji8Var2.b(-1);
            }
            if (i != 0) {
                ji8Var2.r = i;
                int i2 = ((int) (i * f)) / 5;
                if (ji8Var2.n != i2) {
                    ji8Var2.n = i2;
                }
            }
            String h0 = pl.h0((int) ((xi8Var.getVideoDuration() * f) / 1000), false, false);
            ji8Var2.E = h0;
            ji8Var2.F = (int) Math.ceil(ji8Var2.G.measureText(h0));
            ji8Var2.invalidate();
            if (ji8Var2.f != null) {
                Utilities.e.a(ji8Var2.f);
            }
            double videoDuration = (f * xi8Var.getVideoDuration()) / 1000.0d;
            ji8Var2.P = videoDuration;
            String b = xi8Var.b((int) videoDuration);
            if (b != null) {
                ji8Var2.R.e0(b, null, null, null, 0L);
            }
        } else if (photoViewer.G2 != null && (ji8Var = photoViewer.s3) != null) {
            ji8Var.e(photoViewer.S4, f, photoViewer.q3.h - jnc.S);
        }
        ((PhotoViewer) this.b).l2(true);
        ((PhotoViewer) this.b).R2();
    }

    @Override
    public final void i(boolean z) {
        aj2 aj2Var = ((vq6) this.b).b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new mic((byte) 3, aj2Var, z));
        }
    }

    @Override
    public final void invalidate() {
        ((zo4) this.b).o.invalidate();
    }

    @Override
    public final void j() {
        ag8 ag8Var = (ag8) this.b;
        ag8Var.a.c0();
        ag8Var.b.c0();
    }

    @Override
    public final void k() {
        ((ek4) this.b).j0.finish();
    }

    @Override
    public final void l(float f) {
        ((ek4) this.b).j0.v(f);
    }

    @Override
    public final void m(long j) {
        vq6 vq6Var = (vq6) this.b;
        vq6Var.o1 = true;
        aj2 aj2Var = vq6Var.b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new wt(aj2Var, j, (byte) 2));
        }
    }

    @Override
    public final void m0(sm7 sm7Var) {
        k78 k78Var = (k78) this.b;
        if (!TextUtils.isEmpty(sm7Var.b)) {
            k78Var.Z[0].setText(sm7Var.b);
        }
        if (!TextUtils.isEmpty(sm7Var.d)) {
            k78Var.Z[1].setText(sm7Var.d);
        }
        if (!TextUtils.isEmpty(sm7Var.c)) {
            k78Var.Z[2].setText(sm7Var.c);
        }
        int i = sm7Var.n;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    k78Var.x = "female";
                    k78Var.Z[4].setText(ag6.M0(2131747243, null));
                }
            } else {
                k78Var.x = "male";
                k78Var.Z[4].setText(ag6.M0(2131747182, null));
            }
        }
        if (!TextUtils.isEmpty(sm7Var.m)) {
            String str = sm7Var.m;
            k78Var.s = str;
            String str2 = (String) k78Var.Z0.get(str);
            if (str2 != null) {
                k78Var.Z[5].setText(str2);
            }
        }
        if (!TextUtils.isEmpty(sm7Var.l)) {
            String str3 = sm7Var.l;
            k78Var.w = str3;
            String str4 = (String) k78Var.Z0.get(str3);
            if (str4 != null) {
                k78Var.Z[6].setText(str4);
            }
        }
        int i2 = sm7Var.k;
        if (i2 > 0 && sm7Var.j > 0 && sm7Var.i > 0) {
            k78Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(sm7Var.j), Integer.valueOf(sm7Var.i)));
        }
    }

    @Override
    public final void n(boolean z) {
        qib qibVar = ((fib) this.b).a2;
        if (qibVar != null) {
            qibVar.x(-8713, z);
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        dt8 dt8Var = (dt8) this.b;
        bt8 bt8Var = dt8Var.M;
        pl.r(bt8Var);
        bnc bncVar = dt8Var.E;
        if (bncVar != null && bncVar.c0()) {
            pl.e3(bt8Var);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((dt8) this.b).h();
    }

    @Override
    public final FrameLayout p() {
        return ((fib) this.b).G1;
    }

    @Override
    public final hvb q() {
        return ((fib) this.b).A1;
    }

    @Override
    public final void r(tj5 tj5Var) {
        aj2 aj2Var = ((vq6) this.b).b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new k40(aj2Var, tj5Var, (byte) 0));
        }
    }

    @Override
    public final ld1 s() {
        fib fibVar = (fib) this.b;
        fibVar.j2 = true;
        return fibVar.g0();
    }

    @Override
    public final void t(String str) {
        ((ag8) this.b).m0(str);
    }

    @Override
    public final void t0() {
        x84 x84Var = ((vq6) this.b).Y;
        if (x84Var != null) {
            x84Var.a();
        }
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                ikb ikbVar = ikb.e;
                StringBuffer stringBuffer = new StringBuffer("execution(");
                stringBuffer.append(((ia) this.b).m());
                stringBuffer.append(")");
                return stringBuffer.toString();
            case 17:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            default:
                return super.toString();
        }
    }

    @Override
    public final void u() {
        ((vq6) this.b).n1 = true;
    }

    @Override
    public final ld1 w() {
        e38 e38Var = ((fib) this.b).L0;
        for (int i = 0; i < e38Var.getChildCount(); i++) {
            if (e38Var.getChildAt(i) instanceof ld1) {
                return (ld1) e38Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override
    public final void x(int i, int i2) {
        int i3;
        switch (this.a) {
            case 7:
                ah5 ah5Var = (ah5) this.b;
                ah5Var.X = i;
                pl.X3(ah5Var.b);
                return;
            default:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                RectF rectF = ProfileActivity.a7;
                long a = profileActivity.a();
                profileActivity.getMessagesController().W4(i, a);
                if (profileActivity.w2 != null || profileActivity.v2 != null) {
                    UndoView undoView = profileActivity.M;
                    TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(a));
                    TLRPC.UserFull userFull = profileActivity.w2;
                    if (userFull != null) {
                        i3 = userFull.ttl_period;
                    } else {
                        i3 = profileActivity.v2.ttl_period;
                    }
                    undoView.k(a, i2, X1, Integer.valueOf(i3), null, null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void y() {
        x84 x84Var = ((vq6) this.b).Y;
        if (x84Var != null) {
            x84Var.a.j0 = true;
        }
    }

    @Override
    public final boolean z(int i) {
        return false;
    }

    @Override
    public final void z0(long j, int i, long j2) {
        aj2 aj2Var = ((vq6) this.b).b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new j40(aj2Var, i, j, j2, (byte) 0));
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    private final void X() {
    }

    @Override
    public final void K(ArrayList arrayList) {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void o() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void onRenderedFirstFrame(ck ckVar) {
    }

    @Override
    public final void onSeekFinished(ck ckVar) {
    }

    @Override
    public final void onSeekStarted(ck ckVar) {
    }

    @Override
    public final void v(String str) {
    }

    @Override
    public final void x0() {
    }

    @Override
    public final Object mo4get() {
        return new lf6((Context) ((ru5) this.b).a);
    }

    @Override
    public final void onError(bnc bncVar, Exception exc) {
    }

    public qj4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public qj4(byte b, boolean z) {
        this.a = b;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
