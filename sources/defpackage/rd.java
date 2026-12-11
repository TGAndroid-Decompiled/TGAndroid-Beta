package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class rd extends be {
    public float k;
    public ValueAnimator l;
    public boolean m;
    public final c1 n;
    public final ce o;

    public rd(ce ceVar) {
        super(ceVar);
        this.o = ceVar;
        this.n = new c1(this, (byte) 9);
    }

    @Override
    public final void c() {
        this.m = false;
        am.r(this.n);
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
        ce ceVar = this.o;
        Window window = ceVar.getWindow();
        if (this.i && window != null) {
            return window.getAttributes().dimAmount;
        }
        return ceVar.O0;
    }

    @Override
    public final View i() {
        return this.o.Y0;
    }

    @Override
    public final void k(boolean z) {
        if (z && this.m) {
            c1 c1Var = this.n;
            am.r(c1Var);
            am.f3(c1Var);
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
            lf4.g(th, true);
        }
    }

    @Override
    public final void o(View view) {
        ce ceVar = this.o;
        if (ceVar.a > 0) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            ceVar.setContentView(view, layoutParams);
            return;
        }
        ceVar.setContentView(view);
    }

    @Override
    public final void p(WindowManager.LayoutParams layoutParams, boolean z) {
        float f;
        ce ceVar = this.o;
        if (ceVar.g0 == 3) {
            layoutParams.width = -1;
        } else {
            if (ceVar.N0) {
                layoutParams.dimAmount = ceVar.O0;
                layoutParams.flags |= 2;
            } else {
                layoutParams.dimAmount = 0.0f;
                layoutParams.flags &= -3;
            }
            layoutParams.width = ceVar.e();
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
            am.g3(c1Var, 500L);
        } else if (this.m) {
            this.m = false;
            am.r(c1Var);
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
            qd qdVar = new qd(this, r2, window, (byte) 0);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            ofFloat.addUpdateListener(new g0(qdVar, (byte) 5));
            ofFloat.setDuration(220L).setInterpolator(r63.g);
            this.l = ofFloat;
            ValueAnimator[] valueAnimatorArr = {ofFloat};
            return ofFloat;
        }
        return null;
    }
}
