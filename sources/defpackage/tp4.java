package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.provider.Settings;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import org.telegram.messenger.a;
public final class tp4 {
    public static final sva W = new sva(new km4((byte) 8), new km4((byte) 9));
    public static final sva X = new sva(new km4((byte) 10), new km4((byte) 11));
    public int A;
    public int B;
    public float E;
    public float F;
    public mza G;
    public mza H;
    public a8a J;
    public boolean K;
    public float L;
    public float M;
    public boolean N;
    public boolean O;
    public boolean P;
    public AnimatorSet Q;
    public boolean R;
    public final gn8 a;
    public final dn8 b;
    public final Activity c;
    public final boolean d;
    public WindowManager e;
    public boolean g;
    public boolean h;
    public boolean i;
    public sp4 j;
    public mp4 k;
    public hn8 l;
    public View m;
    public ImageView n;
    public mp4 o;
    public ImageView p;
    public ls1 q;
    public rp4 r;
    public ScaleGestureDetector s;
    public xl4 t;
    public boolean u;
    public boolean v;
    public View w;
    public boolean x;
    public ValueAnimator y;
    public boolean z;
    public final WindowManager.LayoutParams f = new WindowManager.LayoutParams();
    public float C = 1.0f;
    public float D = 1.4f;
    public final apc I = new apc(false);
    public final float[] S = new float[2];
    public final kp4 T = new kp4(this, (byte) 2);
    public final np4 U = new np4(this, (byte) 0);
    public final np4 V = new np4(this, (byte) 1);

    public tp4(gn8 gn8Var, Activity activity) {
        this.a = gn8Var;
        dn8 dn8Var = gn8Var.a;
        this.b = dn8Var;
        this.c = activity;
        this.d = dn8Var.L0() == 1;
    }

    public static float e(float f, float f2) {
        return m4f.a(f, n(), (bm.q.y - f2) - n());
    }

    public static int j(float f) {
        float f2;
        Point point = bm.q;
        float min = Math.min(point.x, point.y);
        if (f >= 1.0f) {
            f2 = 0.35f;
        } else {
            f2 = 0.6f;
        }
        return (int) (min * f2);
    }

    public static void k(RectF rectF, int i, int i2) {
        float f;
        float n;
        float n2;
        if (i > 0 && i2 > 0) {
            f = i2 / i;
        } else {
            f = 0.5625f;
        }
        SharedPreferences sharedPreferences = (SharedPreferences) pd3.z(false).b;
        float f2 = sharedPreferences.getFloat("scale_factor", 1.0f);
        float j = j(f) * f2;
        float j2 = ((int) (j(f) * f)) * f2;
        float f3 = sharedPreferences.getFloat("x", -1.0f);
        float f4 = sharedPreferences.getFloat("y", -1.0f);
        if (f3 != -1.0f) {
            n = p(f3, j);
        } else {
            n = (bm.q.x - j) - n();
        }
        if (f4 != -1.0f) {
            n2 = e(f4, j2);
        } else {
            n2 = n();
        }
        float f5 = n2 + bm.m;
        rectF.set(n, f5, j + n, j2 + f5);
    }

    public static float n() {
        return bm.M(16.0f);
    }

    public static float p(float f, float f2) {
        float f3 = (f2 / 2.0f) + f;
        int i = bm.q.x;
        if (f3 >= i / 2.0f) {
            return (i - f2) - n();
        }
        return n();
    }

    public final void a() {
        boolean z;
        Context context;
        int i;
        if (this.h) {
            return;
        }
        if (!this.d && this.b.S() && Settings.canDrawOverlays(this.c)) {
            z = true;
        } else {
            z = false;
        }
        this.g = z;
        if (z) {
            context = a.b;
        } else {
            context = this.c;
        }
        this.e = (WindowManager) context.getSystemService("window");
        WindowManager.LayoutParams layoutParams = this.f;
        layoutParams.token = null;
        layoutParams.gravity = 51;
        layoutParams.format = -3;
        if (this.g) {
            if (Build.VERSION.SDK_INT >= 26) {
                i = 2038;
            } else {
                i = 2002;
            }
            layoutParams.type = i;
        } else {
            layoutParams.type = 2;
        }
        boolean F = this.b.F();
        this.i = F;
        WindowManager.LayoutParams layoutParams2 = this.f;
        layoutParams2.flags = 520;
        if (F) {
            layoutParams2.flags = 8712;
        }
        layoutParams2.dimAmount = 0.0f;
        layoutParams2.width = this.A;
        layoutParams2.height = this.B;
        layoutParams2.x = (int) this.E;
        layoutParams2.y = (int) this.F;
        try {
            bm.v3(this.e, this.j, layoutParams2);
            this.e.addView(this.j, this.f);
            this.h = true;
            bf3.h("floating window added, overlay=" + this.g);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public final boolean b() {
        if (!this.N && !this.K && !this.u && !this.s.isInProgress() && this.R) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        dn8 dn8Var = this.b;
        if (!dn8Var.C2()) {
            return false;
        }
        long n = dn8Var.n();
        long duration = dn8Var.getDuration();
        if (n == -9223372036854775807L || duration < 15000) {
            return false;
        }
        return true;
    }

    public final void d() {
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.z) {
            bm.r(this.V);
            this.z = false;
        }
        bm.r(this.U);
        bm.r(this.T);
        rp4 rp4Var = this.r;
        if (rp4Var != null) {
            rp4Var.removeCallbacks(rp4Var.b);
        }
        this.R = false;
        this.u = false;
        this.w = null;
        this.b.P0();
    }

    public final void f(gl8 gl8Var) {
        m();
        hn8 hn8Var = this.l;
        this.l = null;
        if (hn8Var != null) {
            bm.E2(hn8Var);
        }
        View view = this.m;
        if (view != null) {
            bm.E2(view);
            this.m = null;
        }
        gl8Var.run();
        if (hn8Var != null) {
            SurfaceTexture surfaceTexture = hn8Var.a;
            hn8Var.a = null;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
        }
    }

    public final void g(RectF rectF) {
        sp4 sp4Var = this.j;
        if (sp4Var != null && sp4Var.isAttachedToWindow()) {
            int[] iArr = new int[2];
            this.j.getLocationOnScreen(iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            rectF.set(i, i2, i + this.A, i2 + this.B);
            return;
        }
        float f = this.E;
        float f2 = this.F + bm.m;
        rectF.set(f, f2, this.A + f, this.B + f2);
    }

    public final float h() {
        return Math.max(Math.max(0.0f, -this.E), (this.E + this.A) - bm.q.x);
    }

    public final int i() {
        float f;
        dn8 dn8Var = this.b;
        int U0 = dn8Var.U0();
        int R1 = dn8Var.R1();
        if (U0 > 0 && R1 > 0) {
            f = R1 / U0;
        } else {
            f = 0.5625f;
        }
        return j(f);
    }

    public final void l() {
        if (this.b.k()) {
            this.K = false;
        }
        u();
        s();
        t();
        rp4 rp4Var = this.r;
        if (rp4Var != null) {
            rp4Var.invalidate();
        }
    }

    public final void m() {
        if (!this.h) {
            return;
        }
        this.h = false;
        try {
            this.e.removeViewImmediate(this.j);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public final void o() {
        this.O = true;
        d();
        this.G.d();
        this.H.d();
        float f = this.E;
        int i = this.A;
        float f2 = bm.q.x;
        if ((i / 2.0f) + f < f2 / 2.0f) {
            f2 = -i;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        ofFloat.addUpdateListener(new yn1(this, this.j.getAlpha(), (byte) 5));
        ofFloat.addListener(new op4(this, (byte) 0));
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(f73.f);
        ofFloat.start();
    }

    public final void q(boolean z) {
        if (this.o == null) {
            return;
        }
        float f = 1.0f;
        float f2 = 0.0f;
        if (!z) {
            f2 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(200L);
        this.y = duration;
        duration.setInterpolator(f73.f);
        this.y.addUpdateListener(new md4(this, (byte) 9));
        this.y.addListener(new op4(this, (byte) 1));
        this.y.start();
    }

    public final void r() {
        dn8 dn8Var = this.b;
        if (dn8Var.k()) {
            dn8Var.f();
        } else {
            if (this.K) {
                dn8Var.g(0L);
                this.K = false;
            }
            dn8Var.l();
        }
        l();
        this.a.b.d();
    }

    public final void s() {
        if (this.p == null) {
            return;
        }
        np4 np4Var = this.U;
        bm.r(np4Var);
        if (this.b.k()) {
            this.p.setImageResource(2131232570);
            bm.g3(np4Var, 500L);
            return;
        }
        boolean z = this.K;
        ImageView imageView = this.p;
        if (z) {
            imageView.setImageResource(2131232572);
        } else {
            imageView.setImageResource(2131232571);
        }
    }

    public final void t() {
        if (this.q != null && !this.K) {
            dn8 dn8Var = this.b;
            long duration = dn8Var.getDuration();
            if (duration > 0) {
                this.L = ((float) dn8Var.n()) / ((float) duration);
            }
            this.M = Math.max(this.M, dn8Var.Z1());
            this.q.invalidate();
        }
    }

    public final void u() {
        if (this.h) {
            boolean F = this.b.F();
            boolean z = this.i;
            if (F != z) {
                this.i = !z;
                WindowManager.LayoutParams layoutParams = this.f;
                if (!z) {
                    layoutParams.flags |= 8192;
                } else {
                    layoutParams.flags &= -8193;
                }
                v();
            }
        }
    }

    public final void v() {
        if (this.h) {
            try {
                this.e.updateViewLayout(this.j, this.f);
            } catch (IllegalArgumentException unused) {
                mza mzaVar = this.G;
                if (mzaVar != null) {
                    mzaVar.d();
                    this.H.d();
                }
            }
        }
    }
}
