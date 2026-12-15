package defpackage;

import android.animation.TimeInterpolator;
import android.app.Activity;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class r64 extends FrameLayout {
    public final q64 a;
    public final TransitionSet b;
    public boolean c;

    public r64(Activity activity) {
        super(activity);
        this.c = false;
        setWillNotDraw(false);
        q64 q64Var = new q64(activity);
        this.a = q64Var;
        addView(q64Var, h3f.e(52, 52, 5));
        TransitionSet transitionSet = new TransitionSet();
        this.b = transitionSet;
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new a6((byte) 1));
        transitionSet.setDuration(500L);
        transitionSet.setInterpolator((TimeInterpolator) f73.f);
    }

    public final void a(View.OnClickListener onClickListener, boolean z) {
        if (this.c) {
            return;
        }
        this.c = true;
        if (z) {
            TransitionManager.beginDelayedTransition(this, this.b);
        }
        q64 q64Var = this.a;
        q64Var.w = 255;
        q64Var.n = -1;
        q64Var.s = 0;
        q64Var.r = bm.M(8.0f);
        ViewGroup.LayoutParams layoutParams = q64Var.getLayoutParams();
        layoutParams.width = -1;
        q64Var.setLayoutParams(layoutParams);
        bm.g3(new z24(this, onClickListener, (byte) 6), 500L);
    }

    public q64 getEndCloseView() {
        return this.a;
    }
}
