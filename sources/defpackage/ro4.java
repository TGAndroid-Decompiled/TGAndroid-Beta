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
public final class ro4 {
    public static final rra W = new rra(new el4((byte) 8), new el4((byte) 9));
    public static final rra X = new rra(new el4((byte) 10), new el4((byte) 11));
    public int A;
    public int B;
    public float E;
    public float F;
    public nva G;
    public nva H;
    public n4a J;
    public boolean K;
    public float L;
    public float M;
    public boolean N;
    public boolean O;
    public boolean P;
    public AnimatorSet Q;
    public boolean R;
    public final sj8 a;
    public final oj8 b;
    public final Activity c;
    public final boolean d;
    public WindowManager e;
    public boolean g;
    public boolean h;
    public boolean i;
    public qo4 j;
    public jo4 k;
    public tj8 l;
    public View m;
    public ImageView n;
    public jo4 o;
    public ImageView p;
    public po4 q;
    public oo4 r;
    public ScaleGestureDetector s;
    public do4 t;
    public boolean u;
    public boolean v;
    public View w;
    public boolean x;
    public ValueAnimator y;
    public boolean z;
    public final WindowManager.LayoutParams f = new WindowManager.LayoutParams();
    public float C = 1.0f;
    public float D = 1.4f;
    public final tkc I = new tkc(false);
    public final float[] S = new float[2];
    public final ho4 T = new ho4(this, (byte) 2);
    public final ko4 U = new ko4(this, (byte) 0);
    public final ko4 V = new ko4(this, (byte) 1);

    public ro4(sj8 sj8Var, Activity activity) {
        this.a = sj8Var;
        oj8 oj8Var = sj8Var.a;
        this.b = oj8Var;
        this.c = activity;
        this.d = oj8Var.P() == 1;
    }

    public static float e(float f, float f2) {
        return yze.a(f, n(), (pl.q.y - f2) - n());
    }

    public static int j(float f) {
        float f2;
        Point point = pl.q;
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
        SharedPreferences sharedPreferences = (SharedPreferences) ap3.F(false).b;
        float f2 = sharedPreferences.getFloat("scale_factor", 1.0f);
        float j = j(f) * f2;
        float j2 = ((int) (j(f) * f)) * f2;
        float f3 = sharedPreferences.getFloat("x", -1.0f);
        float f4 = sharedPreferences.getFloat("y", -1.0f);
        if (f3 != -1.0f) {
            n = p(f3, j);
        } else {
            n = (pl.q.x - j) - n();
        }
        if (f4 != -1.0f) {
            n2 = e(f4, j2);
        } else {
            n2 = n();
        }
        float f5 = n2 + pl.m;
        rectF.set(n, f5, j + n, j2 + f5);
    }

    public static float n() {
        return pl.M(16.0f);
    }

    public static float p(float f, float f2) {
        float f3 = (f2 / 2.0f) + f;
        int i = pl.q.x;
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
        if (!this.d && this.b.B() && Settings.canDrawOverlays(this.c)) {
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
        boolean u = this.b.u();
        this.i = u;
        WindowManager.LayoutParams layoutParams2 = this.f;
        layoutParams2.flags = 520;
        if (u) {
            layoutParams2.flags = 8712;
        }
        layoutParams2.dimAmount = 0.0f;
        layoutParams2.width = this.A;
        layoutParams2.height = this.B;
        layoutParams2.x = (int) this.E;
        layoutParams2.y = (int) this.F;
        try {
            pl.u3(this.e, this.j, layoutParams2);
            this.e.addView(this.j, this.f);
            this.h = true;
            fe3.e("floating window added, overlay=" + this.g);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final boolean b() {
        if (!this.N && !this.K && !this.u && !this.s.isInProgress() && this.R) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        oj8 oj8Var = this.b;
        if (!oj8Var.B0()) {
            return false;
        }
        long k = oj8Var.k();
        long duration = oj8Var.getDuration();
        if (k == -9223372036854775807L || duration < 15000) {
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
            pl.r(this.V);
            this.z = false;
        }
        pl.r(this.U);
        pl.r(this.T);
        oo4 oo4Var = this.r;
        if (oo4Var != null) {
            oo4Var.removeCallbacks(oo4Var.b);
        }
        this.R = false;
        this.u = false;
        this.w = null;
        this.b.R();
    }

    public final void f(v58 v58Var) {
        m();
        tj8 tj8Var = this.l;
        this.l = null;
        if (tj8Var != null) {
            pl.D2(tj8Var);
        }
        View view = this.m;
        if (view != null) {
            pl.D2(view);
            this.m = null;
        }
        v58Var.run();
        if (tj8Var != null) {
            SurfaceTexture surfaceTexture = tj8Var.a;
            tj8Var.a = null;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
        }
    }

    public final void g(RectF rectF) {
        qo4 qo4Var = this.j;
        if (qo4Var != null && qo4Var.isAttachedToWindow()) {
            int[] iArr = new int[2];
            this.j.getLocationOnScreen(iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            rectF.set(i, i2, i + this.A, i2 + this.B);
            return;
        }
        float f = this.E;
        float f2 = this.F + pl.m;
        rectF.set(f, f2, this.A + f, this.B + f2);
    }

    public final float h() {
        return Math.max(Math.max(0.0f, -this.E), (this.E + this.A) - pl.q.x);
    }

    public final int i() {
        float f;
        oj8 oj8Var = this.b;
        int S = oj8Var.S();
        int o0 = oj8Var.o0();
        if (S > 0 && o0 > 0) {
            f = o0 / S;
        } else {
            f = 0.5625f;
        }
        return j(f);
    }

    public final void l() {
        if (this.b.g()) {
            this.K = false;
        }
        u();
        s();
        t();
        oo4 oo4Var = this.r;
        if (oo4Var != null) {
            oo4Var.invalidate();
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
            ve4.g(e, true);
        }
    }

    public final void o() {
        this.O = true;
        d();
        this.G.d();
        this.H.d();
        float f = this.E;
        int i = this.A;
        float f2 = pl.q.x;
        if ((i / 2.0f) + f < f2 / 2.0f) {
            f2 = -i;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        ofFloat.addUpdateListener(new sn1(this, this.j.getAlpha(), (byte) 5));
        ofFloat.addListener(new lo4(this, (byte) 0));
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(k63.f);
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
        duration.setInterpolator(k63.f);
        this.y.addUpdateListener(new yh4(this, (byte) 6));
        this.y.addListener(new lo4(this, (byte) 1));
        this.y.start();
    }

    public final void r() {
        oj8 oj8Var = this.b;
        if (oj8Var.g()) {
            oj8Var.b();
        } else {
            if (this.K) {
                oj8Var.d(0L);
                this.K = false;
            }
            oj8Var.j();
        }
        l();
        this.a.b.d();
    }

    public final void s() {
        if (this.p == null) {
            return;
        }
        ko4 ko4Var = this.U;
        pl.r(ko4Var);
        if (this.b.g()) {
            this.p.setImageResource(2131232564);
            pl.f3(ko4Var, 500L);
            return;
        }
        boolean z = this.K;
        ImageView imageView = this.p;
        if (z) {
            imageView.setImageResource(2131232566);
        } else {
            imageView.setImageResource(2131232565);
        }
    }

    public final void t() {
        if (this.q != null && !this.K) {
            oj8 oj8Var = this.b;
            long duration = oj8Var.getDuration();
            if (duration > 0) {
                this.L = ((float) oj8Var.k()) / ((float) duration);
            }
            this.M = Math.max(this.M, oj8Var.q0());
            this.q.invalidate();
        }
    }

    public final void u() {
        if (this.h) {
            boolean u = this.b.u();
            boolean z = this.i;
            if (u != z) {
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
                nva nvaVar = this.G;
                if (nvaVar != null) {
                    nvaVar.d();
                    this.H.d();
                }
            }
        }
    }
}
