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
public final class gp4 {
    public static final nua W = new nua(new ul4((byte) 8), new ul4((byte) 9));
    public static final nua X = new nua(new ul4((byte) 10), new ul4((byte) 11));
    public int A;
    public int B;
    public float E;
    public float F;
    public fya G;
    public fya H;
    public z6a J;
    public boolean K;
    public float L;
    public float M;
    public boolean N;
    public boolean O;
    public boolean P;
    public AnimatorSet Q;
    public boolean R;
    public final nm8 a;
    public final km8 b;
    public final Activity c;
    public final boolean d;
    public WindowManager e;
    public boolean g;
    public boolean h;
    public boolean i;
    public fp4 j;
    public yo4 k;
    public om8 l;
    public View m;
    public ImageView n;
    public yo4 o;
    public ImageView p;
    public ep4 q;
    public dp4 r;
    public ScaleGestureDetector s;
    public so4 t;
    public boolean u;
    public boolean v;
    public View w;
    public boolean x;
    public ValueAnimator y;
    public boolean z;
    public final WindowManager.LayoutParams f = new WindowManager.LayoutParams();
    public float C = 1.0f;
    public float D = 1.4f;
    public final knc I = new knc(false);
    public final float[] S = new float[2];
    public final wo4 T = new wo4(this, (byte) 2);
    public final zo4 U = new zo4(this, (byte) 0);
    public final zo4 V = new zo4(this, (byte) 1);

    public gp4(nm8 nm8Var, Activity activity) {
        this.a = nm8Var;
        km8 km8Var = nm8Var.a;
        this.b = km8Var;
        this.c = activity;
        this.d = km8Var.W() == 1;
    }

    public static float e(float f, float f2) {
        return r2f.a(f, n(), (bm.q.y - f2) - n());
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
        SharedPreferences sharedPreferences = (SharedPreferences) tm4.P(false).b;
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
        if (!this.d && this.b.I() && Settings.canDrawOverlays(this.c)) {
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
        boolean B = this.b.B();
        this.i = B;
        WindowManager.LayoutParams layoutParams2 = this.f;
        layoutParams2.flags = 520;
        if (B) {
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
            pe3.e("floating window added, overlay=" + this.g);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final boolean b() {
        if (!this.N && !this.K && !this.u && !this.s.isInProgress() && this.R) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        km8 km8Var = this.b;
        if (!km8Var.K0()) {
            return false;
        }
        long k = km8Var.k();
        long duration = km8Var.getDuration();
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
            bm.r(this.V);
            this.z = false;
        }
        bm.r(this.U);
        bm.r(this.T);
        dp4 dp4Var = this.r;
        if (dp4Var != null) {
            dp4Var.removeCallbacks(dp4Var.b);
        }
        this.R = false;
        this.u = false;
        this.w = null;
        this.b.Y();
    }

    public final void f(mk8 mk8Var) {
        m();
        om8 om8Var = this.l;
        this.l = null;
        if (om8Var != null) {
            bm.E2(om8Var);
        }
        View view = this.m;
        if (view != null) {
            bm.E2(view);
            this.m = null;
        }
        mk8Var.run();
        if (om8Var != null) {
            SurfaceTexture surfaceTexture = om8Var.a;
            om8Var.a = null;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
        }
    }

    public final void g(RectF rectF) {
        fp4 fp4Var = this.j;
        if (fp4Var != null && fp4Var.isAttachedToWindow()) {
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
        km8 km8Var = this.b;
        int Z = km8Var.Z();
        int x0 = km8Var.x0();
        if (Z > 0 && x0 > 0) {
            f = x0 / Z;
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
        dp4 dp4Var = this.r;
        if (dp4Var != null) {
            dp4Var.invalidate();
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
            mf4.g(e, true);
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
        ofFloat.addUpdateListener(new co1(this, this.j.getAlpha(), (byte) 5));
        ofFloat.addListener(new ap4(this, (byte) 0));
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(t63.f);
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
        duration.setInterpolator(t63.f);
        this.y.addUpdateListener(new gc4(this, (byte) 11));
        this.y.addListener(new ap4(this, (byte) 1));
        this.y.start();
    }

    public final void r() {
        km8 km8Var = this.b;
        if (km8Var.g()) {
            km8Var.b();
        } else {
            if (this.K) {
                km8Var.f(0L);
                this.K = false;
            }
            km8Var.i();
        }
        l();
        this.a.b.d();
    }

    public final void s() {
        if (this.p == null) {
            return;
        }
        zo4 zo4Var = this.U;
        bm.r(zo4Var);
        if (this.b.g()) {
            this.p.setImageResource(2131232570);
            bm.g3(zo4Var, 500L);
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
            km8 km8Var = this.b;
            long duration = km8Var.getDuration();
            if (duration > 0) {
                this.L = ((float) km8Var.k()) / ((float) duration);
            }
            this.M = Math.max(this.M, km8Var.y0());
            this.q.invalidate();
        }
    }

    public final void u() {
        if (this.h) {
            boolean B = this.b.B();
            boolean z = this.i;
            if (B != z) {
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
                fya fyaVar = this.G;
                if (fyaVar != null) {
                    fyaVar.d();
                    this.H.d();
                }
            }
        }
    }
}
