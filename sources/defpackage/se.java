package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class se extends cf {
    public float k;
    public ValueAnimator l;
    public boolean m;
    public final b1 n;
    public final df o;

    public se(df dfVar) {
        super(dfVar);
        this.o = dfVar;
        this.n = new b1(this, (byte) 11);
    }

    @Override
    public final void c() {
        this.m = false;
        an.r(this.n);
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
        df dfVar = this.o;
        Window window = dfVar.getWindow();
        if (this.i && window != null) {
            return window.getAttributes().dimAmount;
        }
        return dfVar.R0;
    }

    @Override
    public final View i() {
        return this.o.b1;
    }

    @Override
    public final void k(boolean z) {
        if (z && this.m) {
            b1 b1Var = this.n;
            an.r(b1Var);
            an.h3(b1Var);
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
            mk4.g(th, true);
        }
    }

    @Override
    public final void o(View view) {
        df dfVar = this.o;
        if (dfVar.a > 0) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            dfVar.setContentView(view, layoutParams);
            return;
        }
        dfVar.setContentView(view);
    }

    @Override
    public final void p(WindowManager.LayoutParams layoutParams, boolean z) {
        float f;
        df dfVar = this.o;
        if (dfVar.j0 == 3) {
            layoutParams.width = -1;
        } else {
            if (dfVar.Q0) {
                layoutParams.dimAmount = dfVar.R0;
                layoutParams.flags |= 2;
            } else {
                layoutParams.dimAmount = 0.0f;
                layoutParams.flags &= -3;
            }
            layoutParams.width = dfVar.e();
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
            an.i3(b1Var, 500L);
        } else if (this.m) {
            this.m = false;
            an.r(b1Var);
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
            vo7 vo7Var = new vo7(this, r2, window, (byte) 1);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            ofFloat.addUpdateListener(new f0(vo7Var, (byte) 6));
            ofFloat.setDuration(220L).setInterpolator(d93.g);
            this.l = ofFloat;
            ValueAnimator[] valueAnimatorArr = {ofFloat};
            return ofFloat;
        }
        return null;
    }
}
