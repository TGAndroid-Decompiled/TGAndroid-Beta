package defpackage;

import android.animation.TimeInterpolator;
import android.app.Activity;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class a54 extends FrameLayout {
    public final z44 a;
    public final TransitionSet b;
    public boolean c;

    public a54(Activity activity) {
        super(activity);
        this.c = false;
        setWillNotDraw(false);
        z44 z44Var = new z44(activity);
        this.a = z44Var;
        addView(z44Var, uxe.e(52, 52, 5));
        TransitionSet transitionSet = new TransitionSet();
        this.b = transitionSet;
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new a6((byte) 1));
        transitionSet.setDuration(500L);
        transitionSet.setInterpolator((TimeInterpolator) q53.f);
    }

    public final void a(View.OnClickListener onClickListener, boolean z) {
        if (this.c) {
            return;
        }
        this.c = true;
        if (z) {
            TransitionManager.beginDelayedTransition(this, this.b);
        }
        z44 z44Var = this.a;
        z44Var.w = 255;
        z44Var.n = -1;
        z44Var.s = 0;
        z44Var.r = gl.M(8.0f);
        ViewGroup.LayoutParams layoutParams = z44Var.getLayoutParams();
        layoutParams.width = -1;
        z44Var.setLayoutParams(layoutParams);
        gl.e3(new i14(this, onClickListener, (byte) 7), 500L);
    }

    public z44 getEndCloseView() {
        return this.a;
    }
}
