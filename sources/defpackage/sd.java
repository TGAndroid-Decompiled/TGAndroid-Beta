package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class sd extends ce {
    public float k;
    public ValueAnimator l;
    public boolean m;
    public final c1 n;
    public final de o;

    public sd(de deVar) {
        super(deVar);
        this.o = deVar;
        this.n = new c1(this, (byte) 9);
    }

    @Override
    public final void c() {
        this.m = false;
        bm.r(this.n);
        ValueAnimator valueAnimator = this.l;
        if (valueAnimator != null) {
            this.l = null;
            valueAnimator.cancel();
        }
    }

    @Override
    public final ValueAnimator e() {
        return r(0.0f);
    }

    @Override
    public final View f() {
        return this.o.Y0;
    }

    @Override
    public final float h() {
        de deVar = this.o;
        Window window = deVar.getWindow();
        if (this.i && window != null) {
            return window.getAttributes().dimAmount;
        }
        return deVar.O0;
    }

    @Override
    public final View i() {
        return this.o.Y0;
    }

    @Override
    public final void k(boolean z) {
        if (z && this.m) {
            c1 c1Var = this.n;
            bm.r(c1Var);
            bm.f3(c1Var);
        }
    }

    @Override
    public final void n(int i) {
        Window window = this.o.getWindow();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.copyFrom(window.getAttributes());
        layoutParams.width = i;
        try {
            window.setAttributes(layoutParams);
        } catch (Throwable th) {
            cg4.g(th, true);
        }
    }

    @Override
    public final void o(View view) {
        de deVar = this.o;
        if (deVar.a > 0) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            deVar.setContentView(view, layoutParams);
            return;
        }
        deVar.setContentView(view);
    }

    @Override
    public final void p(WindowManager.LayoutParams layoutParams, boolean z) {
        float f;
        de deVar = this.o;
        if (deVar.g0 == 3) {
            layoutParams.width = -1;
        } else {
            if (deVar.N0) {
                layoutParams.dimAmount = deVar.O0;
                layoutParams.flags |= 2;
            } else {
                layoutParams.dimAmount = 0.0f;
                layoutParams.flags &= -3;
            }
            layoutParams.width = deVar.e();
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            layoutParams.layoutInDisplayCutoutMode = 0;
        }
        if (z && i >= 30) {
            this.i = true;
            layoutParams.windowAnimations = 2131755178;
            if ((layoutParams.flags & 2) != 0) {
                f = layoutParams.dimAmount;
            } else {
                f = 0.0f;
            }
            this.k = f;
            if (f > 0.0f) {
                layoutParams.dimAmount = 0.0f;
            }
        }
    }

    @Override
    public final void q() {
        View view;
        Window window = this.o.getWindow();
        if (window != null) {
            view = window.peekDecorView();
        } else {
            view = null;
        }
        this.m = true;
        c1 c1Var = this.n;
        if (window != null && (window.getAttributes().flags & 131072) == 0 && (view == null || !view.hasWindowFocus())) {
            bm.g3(c1Var, 500L);
        } else if (this.m) {
            this.m = false;
            bm.r(c1Var);
            ValueAnimator r = r(this.k);
            if (r != null) {
                r.start();
            }
        }
    }

    public final ValueAnimator r(float f) {
        Window window = this.o.getWindow();
        if (window != null && this.k > 0.0f) {
            ValueAnimator valueAnimator = this.l;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = window.getAttributes().dimAmount;
            rd rdVar = new rd(this, r2, window, (byte) 0);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            ofFloat.addUpdateListener(new g0(rdVar, (byte) 5));
            ofFloat.setDuration(220L).setInterpolator(f73.g);
            this.l = ofFloat;
            ValueAnimator[] valueAnimatorArr = {ofFloat};
            return ofFloat;
        }
        return null;
    }
}
