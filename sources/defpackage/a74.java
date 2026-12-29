package defpackage;

import android.animation.TimeInterpolator;
import android.app.Activity;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class a74 extends FrameLayout {
    public final z64 a;
    public final TransitionSet b;
    public boolean c;

    public a74(Activity activity) {
        super(activity);
        this.c = false;
        setWillNotDraw(false);
        z64 z64Var = new z64(activity);
        this.a = z64Var;
        addView(z64Var, euh.e(52, 52, 5));
        TransitionSet transitionSet = new TransitionSet();
        this.b = transitionSet;
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new z5((byte) 1));
        transitionSet.setDuration(500L);
        transitionSet.setInterpolator((TimeInterpolator) i63.f);
    }

    public final void a(View.OnClickListener onClickListener, boolean z) {
        if (this.c) {
            return;
        }
        this.c = true;
        if (z) {
            TransitionManager.beginDelayedTransition(this, this.b);
        }
        z64 z64Var = this.a;
        z64Var.w = 255;
        z64Var.n = -1;
        z64Var.s = 0;
        z64Var.r = nm.M(8.0f);
        ViewGroup.LayoutParams layoutParams = z64Var.getLayoutParams();
        layoutParams.width = -1;
        z64Var.setLayoutParams(layoutParams);
        nm.i3(new c04(this, onClickListener, (byte) 9), 500L);
    }

    public z64 getEndCloseView() {
        return this.a;
    }
}
