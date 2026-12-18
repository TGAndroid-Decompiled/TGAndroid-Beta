package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class td extends de {
    public float k;
    public ValueAnimator l;
    public boolean m;
    public final b1 n;
    public final ee o;

    public td(ee eeVar) {
        super(eeVar);
        this.o = eeVar;
        this.n = new b1(this, (byte) 9);
    }

    @Override
    public final void c() {
        this.m = false;
        cm.r(this.n);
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
        return this.o.b1;
    }

    @Override
    public final float h() {
        ee eeVar = this.o;
        Window window = eeVar.getWindow();
        if (this.i && window != null) {
            return window.getAttributes().dimAmount;
        }
        return eeVar.R0;
    }

    @Override
    public final View i() {
        return this.o.b1;
    }

    @Override
    public final void k(boolean z) {
        if (z && this.m) {
            b1 b1Var = this.n;
            cm.r(b1Var);
            cm.f3(b1Var);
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
            pj4.g(th, true);
        }
    }

    @Override
    public final void o(View view) {
        ee eeVar = this.o;
        if (eeVar.a > 0) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            eeVar.setContentView(view, layoutParams);
            return;
        }
        eeVar.setContentView(view);
    }

    @Override
    public final void p(WindowManager.LayoutParams layoutParams, boolean z) {
        float f;
        ee eeVar = this.o;
        if (eeVar.j0 == 3) {
            layoutParams.width = -1;
        } else {
            if (eeVar.Q0) {
                layoutParams.dimAmount = eeVar.R0;
                layoutParams.flags |= 2;
            } else {
                layoutParams.dimAmount = 0.0f;
                layoutParams.flags &= -3;
            }
            layoutParams.width = eeVar.e();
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
        b1 b1Var = this.n;
        if (window != null && (window.getAttributes().flags & 131072) == 0 && (view == null || !view.hasWindowFocus())) {
            cm.g3(b1Var, 500L);
        } else if (this.m) {
            this.m = false;
            cm.r(b1Var);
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
            sd sdVar = new sd(this, r2, window, (byte) 0);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            ofFloat.addUpdateListener(new f0(sdVar, (byte) 5));
            ofFloat.setDuration(220L).setInterpolator(i83.g);
            this.l = ofFloat;
            ValueAnimator[] valueAnimatorArr = {ofFloat};
            return ofFloat;
        }
        return null;
    }
}
