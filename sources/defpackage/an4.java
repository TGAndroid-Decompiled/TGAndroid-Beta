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
public final class an4 {
    public static final voa W = new voa(new qj4((byte) 8), new qj4((byte) 9));
    public static final voa X = new voa(new qj4((byte) 10), new qj4((byte) 11));
    public int A;
    public int B;
    public float E;
    public float F;
    public qsa G;
    public qsa H;
    public v1a J;
    public boolean K;
    public float L;
    public float M;
    public boolean N;
    public boolean O;
    public boolean P;
    public AnimatorSet Q;
    public boolean R;
    public final xg8 a;
    public final ug8 b;
    public final Activity c;
    public final boolean d;
    public WindowManager e;
    public boolean g;
    public boolean h;
    public boolean i;
    public zm4 j;
    public tm4 k;
    public yg8 l;
    public View m;
    public ImageView n;
    public tm4 o;
    public ImageView p;
    public zc q;
    public ym4 r;
    public ScaleGestureDetector s;
    public tk3 t;
    public boolean u;
    public boolean v;
    public View w;
    public boolean x;
    public ValueAnimator y;
    public boolean z;
    public final WindowManager.LayoutParams f = new WindowManager.LayoutParams();
    public float C = 1.0f;
    public float D = 1.4f;
    public final thc I = new thc(false);
    public final float[] S = new float[2];
    public final rm4 T = new rm4(this, (byte) 2);
    public final um4 U = new um4(this, (byte) 0);
    public final um4 V = new um4(this, (byte) 1);

    public an4(xg8 xg8Var, Activity activity) {
        this.a = xg8Var;
        ug8 ug8Var = xg8Var.a;
        this.b = ug8Var;
        this.c = activity;
        this.d = ug8Var.R() == 1;
    }

    public static float e(float f, float f2) {
        return owe.a(f, n(), (hm.q.y - f2) - n());
    }

    public static int j(float f) {
        float f2;
        Point point = hm.q;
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
        SharedPreferences sharedPreferences = (SharedPreferences) ci4.K(false).b;
        float f2 = sharedPreferences.getFloat("scale_factor", 1.0f);
        float j = j(f) * f2;
        float j2 = ((int) (j(f) * f)) * f2;
        float f3 = sharedPreferences.getFloat("x", -1.0f);
        float f4 = sharedPreferences.getFloat("y", -1.0f);
        if (f3 != -1.0f) {
            n = p(f3, j);
        } else {
            n = (hm.q.x - j) - n();
        }
        if (f4 != -1.0f) {
            n2 = e(f4, j2);
        } else {
            n2 = n();
        }
        float f5 = n2 + hm.m;
        rectF.set(n, f5, j + n, j2 + f5);
    }

    public static float n() {
        return hm.L(16.0f);
    }

    public static float p(float f, float f2) {
        float f3 = (f2 / 2.0f) + f;
        int i = hm.q.x;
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
        if (!this.d && this.b.D() && Settings.canDrawOverlays(this.c)) {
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
            hm.s3(this.e, this.j, layoutParams2);
            this.e.addView(this.j, this.f);
            this.h = true;
            nd3.e("floating window added, overlay=" + this.g);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final boolean b() {
        if (!this.N && !this.K && !this.u && !this.s.isInProgress() && this.R) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        ug8 ug8Var = this.b;
        if (!ug8Var.z0()) {
            return false;
        }
        long k = ug8Var.k();
        long duration = ug8Var.getDuration();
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
            hm.r(this.V);
            this.z = false;
        }
        hm.r(this.U);
        hm.r(this.T);
        ym4 ym4Var = this.r;
        if (ym4Var != null) {
            ym4Var.removeCallbacks(ym4Var.b);
        }
        this.R = false;
        this.u = false;
        this.w = null;
        this.b.S();
    }

    public final void f(z48 z48Var) {
        m();
        yg8 yg8Var = this.l;
        this.l = null;
        if (yg8Var != null) {
            hm.B2(yg8Var);
        }
        View view = this.m;
        if (view != null) {
            hm.B2(view);
            this.m = null;
        }
        z48Var.run();
        if (yg8Var != null) {
            SurfaceTexture surfaceTexture = yg8Var.a;
            yg8Var.a = null;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
        }
    }

    public final void g(RectF rectF) {
        zm4 zm4Var = this.j;
        if (zm4Var != null && zm4Var.isAttachedToWindow()) {
            int[] iArr = new int[2];
            this.j.getLocationOnScreen(iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            rectF.set(i, i2, i + this.A, i2 + this.B);
            return;
        }
        float f = this.E;
        float f2 = this.F + hm.m;
        rectF.set(f, f2, this.A + f, this.B + f2);
    }

    public final float h() {
        return Math.max(Math.max(0.0f, -this.E), (this.E + this.A) - hm.q.x);
    }

    public final int i() {
        float f;
        ug8 ug8Var = this.b;
        int T = ug8Var.T();
        int o0 = ug8Var.o0();
        if (T > 0 && o0 > 0) {
            f = o0 / T;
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
        ym4 ym4Var = this.r;
        if (ym4Var != null) {
            ym4Var.invalidate();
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
            fd4.g(e, true);
        }
    }

    public final void o() {
        this.O = true;
        d();
        this.G.d();
        this.H.d();
        float f = this.E;
        int i = this.A;
        float f2 = hm.q.x;
        if ((i / 2.0f) + f < f2 / 2.0f) {
            f2 = -i;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        ofFloat.addUpdateListener(new qn1(this, this.j.getAlpha(), (byte) 5));
        ofFloat.addListener(new vm4(this, (byte) 0));
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(r53.f);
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
        duration.setInterpolator(r53.f);
        this.y.addUpdateListener(new ah4(this, (byte) 4));
        this.y.addListener(new vm4(this, (byte) 1));
        this.y.start();
    }

    public final void r() {
        ug8 ug8Var = this.b;
        if (ug8Var.i()) {
            ug8Var.b();
        } else {
            if (this.K) {
                ug8Var.g(0L);
                this.K = false;
            }
            ug8Var.j();
        }
        l();
        this.a.b.d();
    }

    public final void s() {
        if (this.p == null) {
            return;
        }
        um4 um4Var = this.U;
        hm.r(um4Var);
        if (this.b.i()) {
            this.p.setImageResource(2131232561);
            hm.d3(um4Var, 500L);
            return;
        }
        boolean z = this.K;
        ImageView imageView = this.p;
        if (z) {
            imageView.setImageResource(2131232563);
        } else {
            imageView.setImageResource(2131232562);
        }
    }

    public final void t() {
        if (this.q != null && !this.K) {
            ug8 ug8Var = this.b;
            long duration = ug8Var.getDuration();
            if (duration > 0) {
                this.L = ((float) ug8Var.k()) / ((float) duration);
            }
            this.M = Math.max(this.M, ug8Var.p0());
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
                qsa qsaVar = this.G;
                if (qsaVar != null) {
                    qsaVar.d();
                    this.H.d();
                }
            }
        }
    }
}
