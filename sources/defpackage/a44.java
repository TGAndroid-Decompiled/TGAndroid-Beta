package defpackage;

import android.animation.TimeInterpolator;
import android.app.Activity;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class a44 extends FrameLayout {
    public final z34 a;
    public final TransitionSet b;
    public boolean c;

    public a44(Activity activity) {
        super(activity);
        this.c = false;
        setWillNotDraw(false);
        z34 z34Var = new z34(activity);
        this.a = z34Var;
        addView(z34Var, que.e(52, 52, 5));
        TransitionSet transitionSet = new TransitionSet();
        this.b = transitionSet;
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new a6((byte) 1));
        transitionSet.setDuration(500L);
        transitionSet.setInterpolator((TimeInterpolator) t43.f);
    }

    public final void a(View.OnClickListener onClickListener, boolean z) {
        if (this.c) {
            return;
        }
        this.c = true;
        if (z) {
            TransitionManager.beginDelayedTransition(this, this.b);
        }
        z34 z34Var = this.a;
        z34Var.w = 255;
        z34Var.n = -1;
        z34Var.s = 0;
        z34Var.r = gl.M(8.0f);
        ViewGroup.LayoutParams layoutParams = z34Var.getLayoutParams();
        layoutParams.width = -1;
        z34Var.setLayoutParams(layoutParams);
        gl.e3(new ey3(this, onClickListener, (byte) 8), 500L);
    }

    public z34 getEndCloseView() {
        return this.a;
    }
}
