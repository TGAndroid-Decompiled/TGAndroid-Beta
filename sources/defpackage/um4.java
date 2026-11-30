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
public final class um4 {
    public static final noa W = new noa(new uj4((byte) 6), new uj4((byte) 7));
    public static final noa X = new noa(new uj4((byte) 8), new uj4((byte) 9));
    public int A;
    public int B;
    public float E;
    public float F;
    public hsa G;
    public hsa H;
    public n1a J;
    public boolean K;
    public float L;
    public float M;
    public boolean N;
    public boolean O;
    public boolean P;
    public AnimatorSet Q;
    public boolean R;
    public final og8 a;
    public final lg8 b;
    public final Activity c;
    public final boolean d;
    public WindowManager e;
    public boolean g;
    public boolean h;
    public boolean i;
    public tm4 j;
    public mm4 k;
    public pg8 l;
    public View m;
    public ImageView n;
    public mm4 o;
    public ImageView p;
    public sm4 q;
    public rm4 r;
    public ScaleGestureDetector s;
    public ui4 t;
    public boolean u;
    public boolean v;
    public View w;
    public boolean x;
    public ValueAnimator y;
    public boolean z;
    public final WindowManager.LayoutParams f = new WindowManager.LayoutParams();
    public float C = 1.0f;
    public float D = 1.4f;
    public final ihc I = new ihc(false);
    public final float[] S = new float[2];
    public final jm4 T = new jm4(this, (byte) 2);
    public final nm4 U = new nm4(this, (byte) 0);
    public final nm4 V = new nm4(this, (byte) 1);

    public um4(og8 og8Var, Activity activity) {
        this.a = og8Var;
        lg8 lg8Var = og8Var.a;
        this.b = lg8Var;
        this.c = activity;
        this.d = lg8Var.S() == 1;
    }

    public static float e(float f, float f2) {
        return bwe.a(f, n(), (gl.q.y - f2) - n());
    }

    public static int j(float f) {
        float f2;
        Point point = gl.q;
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
        SharedPreferences sharedPreferences = (SharedPreferences) hk4.Q(false).b;
        float f2 = sharedPreferences.getFloat("scale_factor", 1.0f);
        float j = j(f) * f2;
        float j2 = ((int) (j(f) * f)) * f2;
        float f3 = sharedPreferences.getFloat("x", -1.0f);
        float f4 = sharedPreferences.getFloat("y", -1.0f);
        if (f3 != -1.0f) {
            n = p(f3, j);
        } else {
            n = (gl.q.x - j) - n();
        }
        if (f4 != -1.0f) {
            n2 = e(f4, j2);
        } else {
            n2 = n();
        }
        float f5 = n2 + gl.m;
        rectF.set(n, f5, j + n, j2 + f5);
    }

    public static float n() {
        return gl.M(16.0f);
    }

    public static float p(float f, float f2) {
        float f3 = (f2 / 2.0f) + f;
        int i = gl.q.x;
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
        if (!this.d && this.b.E() && Settings.canDrawOverlays(this.c)) {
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
        boolean v = this.b.v();
        this.i = v;
        WindowManager.LayoutParams layoutParams2 = this.f;
        layoutParams2.flags = 520;
        if (v) {
            layoutParams2.flags = 8712;
        }
        layoutParams2.dimAmount = 0.0f;
        layoutParams2.width = this.A;
        layoutParams2.height = this.B;
        layoutParams2.x = (int) this.E;
        layoutParams2.y = (int) this.F;
        try {
            gl.t3(this.e, this.j, layoutParams2);
            this.e.addView(this.j, this.f);
            this.h = true;
            oc3.e("floating window added, overlay=" + this.g);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final boolean b() {
        if (!this.N && !this.K && !this.u && !this.s.isInProgress() && this.R) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        lg8 lg8Var = this.b;
        if (!lg8Var.E0()) {
            return false;
        }
        long k = lg8Var.k();
        long duration = lg8Var.getDuration();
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
            gl.r(this.V);
            this.z = false;
        }
        gl.r(this.U);
        gl.r(this.T);
        rm4 rm4Var = this.r;
        if (rm4Var != null) {
            rm4Var.removeCallbacks(rm4Var.b);
        }
        this.R = false;
        this.u = false;
        this.w = null;
        this.b.T();
    }

    public final void f(h58 h58Var) {
        m();
        pg8 pg8Var = this.l;
        this.l = null;
        if (pg8Var != null) {
            gl.C2(pg8Var);
        }
        View view = this.m;
        if (view != null) {
            gl.C2(view);
            this.m = null;
        }
        h58Var.run();
        if (pg8Var != null) {
            SurfaceTexture surfaceTexture = pg8Var.a;
            pg8Var.a = null;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
        }
    }

    public final void g(RectF rectF) {
        tm4 tm4Var = this.j;
        if (tm4Var != null && tm4Var.isAttachedToWindow()) {
            int[] iArr = new int[2];
            this.j.getLocationOnScreen(iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            rectF.set(i, i2, i + this.A, i2 + this.B);
            return;
        }
        float f = this.E;
        float f2 = this.F + gl.m;
        rectF.set(f, f2, this.A + f, this.B + f2);
    }

    public final float h() {
        return Math.max(Math.max(0.0f, -this.E), (this.E + this.A) - gl.q.x);
    }

    public final int i() {
        float f;
        lg8 lg8Var = this.b;
        int U = lg8Var.U();
        int q0 = lg8Var.q0();
        if (U > 0 && q0 > 0) {
            f = q0 / U;
        } else {
            f = 0.5625f;
        }
        return j(f);
    }

    public final void l() {
        if (this.b.i()) {
            this.K = false;
        }
        u();
        s();
        t();
        rm4 rm4Var = this.r;
        if (rm4Var != null) {
            rm4Var.invalidate();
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
            yc4.g(e, true);
        }
    }

    public final void o() {
        this.O = true;
        d();
        this.G.d();
        this.H.d();
        float f = this.E;
        int i = this.A;
        float f2 = gl.q.x;
        if ((i / 2.0f) + f < f2 / 2.0f) {
            f2 = -i;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        ofFloat.addUpdateListener(new sm1(this, this.j.getAlpha(), (byte) 5));
        ofFloat.addListener(new om4(this, (byte) 0));
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(t43.f);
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
        duration.setInterpolator(t43.f);
        this.y.addUpdateListener(new zh4(this, (byte) 3));
        this.y.addListener(new om4(this, (byte) 1));
        this.y.start();
    }

    public final void r() {
        lg8 lg8Var = this.b;
        if (lg8Var.i()) {
            lg8Var.b();
        } else {
            if (this.K) {
                lg8Var.g(0L);
                this.K = false;
            }
            lg8Var.j();
        }
        l();
        this.a.b.d();
    }

    public final void s() {
        if (this.p == null) {
            return;
        }
        nm4 nm4Var = this.U;
        gl.r(nm4Var);
        if (this.b.i()) {
            this.p.setImageResource(2131232563);
            gl.e3(nm4Var, 500L);
            return;
        }
        boolean z = this.K;
        ImageView imageView = this.p;
        if (z) {
            imageView.setImageResource(2131232565);
        } else {
            imageView.setImageResource(2131232564);
        }
    }

    public final void t() {
        if (this.q != null && !this.K) {
            lg8 lg8Var = this.b;
            long duration = lg8Var.getDuration();
            if (duration > 0) {
                this.L = ((float) lg8Var.k()) / ((float) duration);
            }
            this.M = Math.max(this.M, lg8Var.r0());
            this.q.invalidate();
        }
    }

    public final void u() {
        if (this.h) {
            boolean v = this.b.v();
            boolean z = this.i;
            if (v != z) {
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
                hsa hsaVar = this.G;
                if (hsaVar != null) {
                    hsaVar.d();
                    this.H.d();
                }
            }
        }
    }
}
