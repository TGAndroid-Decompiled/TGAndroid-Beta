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
public final class up4 {
    public static final vva W = new vva(new lm4((byte) 8), new lm4((byte) 9));
    public static final vva X = new vva(new lm4((byte) 10), new lm4((byte) 11));
    public int A;
    public int B;
    public float E;
    public float F;
    public pza G;
    public pza H;
    public d8a J;
    public boolean K;
    public float L;
    public float M;
    public boolean N;
    public boolean O;
    public boolean P;
    public AnimatorSet Q;
    public boolean R;
    public final jn8 a;
    public final gn8 b;
    public final Activity c;
    public final boolean d;
    public WindowManager e;
    public boolean g;
    public boolean h;
    public boolean i;
    public tp4 j;
    public np4 k;
    public kn8 l;
    public View m;
    public ImageView n;
    public np4 o;
    public ImageView p;
    public ls1 q;
    public sp4 r;
    public ScaleGestureDetector s;
    public yl4 t;
    public boolean u;
    public boolean v;
    public View w;
    public boolean x;
    public ValueAnimator y;
    public boolean z;
    public final WindowManager.LayoutParams f = new WindowManager.LayoutParams();
    public float C = 1.0f;
    public float D = 1.4f;
    public final epc I = new epc(false);
    public final float[] S = new float[2];
    public final lp4 T = new lp4(this, (byte) 2);
    public final op4 U = new op4(this, (byte) 0);
    public final op4 V = new op4(this, (byte) 1);

    public up4(jn8 jn8Var, Activity activity) {
        this.a = jn8Var;
        gn8 gn8Var = jn8Var.a;
        this.b = gn8Var;
        this.c = activity;
        this.d = gn8Var.L0() == 1;
    }

    public static float e(float f, float f2) {
        return q4f.a(f, n(), (bm.q.y - f2) - n());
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
            cg4.g(e, true);
        }
    }

    public final boolean b() {
        if (!this.N && !this.K && !this.u && !this.s.isInProgress() && this.R) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        gn8 gn8Var = this.b;
        if (!gn8Var.C2()) {
            return false;
        }
        long n = gn8Var.n();
        long duration = gn8Var.getDuration();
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
        sp4 sp4Var = this.r;
        if (sp4Var != null) {
            sp4Var.removeCallbacks(sp4Var.b);
        }
        this.R = false;
        this.u = false;
        this.w = null;
        this.b.P0();
    }

    public final void f(il8 il8Var) {
        m();
        kn8 kn8Var = this.l;
        this.l = null;
        if (kn8Var != null) {
            bm.E2(kn8Var);
        }
        View view = this.m;
        if (view != null) {
            bm.E2(view);
            this.m = null;
        }
        il8Var.run();
        if (kn8Var != null) {
            SurfaceTexture surfaceTexture = kn8Var.a;
            kn8Var.a = null;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
        }
    }

    public final void g(RectF rectF) {
        tp4 tp4Var = this.j;
        if (tp4Var != null && tp4Var.isAttachedToWindow()) {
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
        gn8 gn8Var = this.b;
        int U0 = gn8Var.U0();
        int R1 = gn8Var.R1();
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
        sp4 sp4Var = this.r;
        if (sp4Var != null) {
            sp4Var.invalidate();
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
            cg4.g(e, true);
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
        ofFloat.addListener(new pp4(this, (byte) 0));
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
        this.y.addUpdateListener(new nd4(this, (byte) 9));
        this.y.addListener(new pp4(this, (byte) 1));
        this.y.start();
    }

    public final void r() {
        gn8 gn8Var = this.b;
        if (gn8Var.k()) {
            gn8Var.f();
        } else {
            if (this.K) {
                gn8Var.g(0L);
                this.K = false;
            }
            gn8Var.l();
        }
        l();
        this.a.b.d();
    }

    public final void s() {
        if (this.p == null) {
            return;
        }
        op4 op4Var = this.U;
        bm.r(op4Var);
        if (this.b.k()) {
            this.p.setImageResource(2131232570);
            bm.g3(op4Var, 500L);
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
            gn8 gn8Var = this.b;
            long duration = gn8Var.getDuration();
            if (duration > 0) {
                this.L = ((float) gn8Var.n()) / ((float) duration);
            }
            this.M = Math.max(this.M, gn8Var.Z1());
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
                pza pzaVar = this.G;
                if (pzaVar != null) {
                    pzaVar.d();
                    this.H.d();
                }
            }
        }
    }
}
