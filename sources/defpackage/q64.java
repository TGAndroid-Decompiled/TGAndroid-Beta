package defpackage;

import android.animation.TimeInterpolator;
import android.app.Activity;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class q64 extends FrameLayout {
    public final p64 a;
    public final TransitionSet b;
    public boolean c;

    public q64(Activity activity) {
        super(activity);
        this.c = false;
        setWillNotDraw(false);
        p64 p64Var = new p64(activity);
        this.a = p64Var;
        addView(p64Var, o6f.e(52, 52, 5));
        TransitionSet transitionSet = new TransitionSet();
        this.b = transitionSet;
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new a6((byte) 1));
        transitionSet.setDuration(500L);
        transitionSet.setInterpolator((TimeInterpolator) a73.f);
    }

    public final void a(View.OnClickListener onClickListener, boolean z) {
        if (this.c) {
            return;
        }
        this.c = true;
        if (z) {
            TransitionManager.beginDelayedTransition(this, this.b);
        }
        p64 p64Var = this.a;
        p64Var.w = 255;
        p64Var.n = -1;
        p64Var.s = 0;
        p64Var.r = bm.M(8.0f);
        ViewGroup.LayoutParams layoutParams = p64Var.getLayoutParams();
        layoutParams.width = -1;
        p64Var.setLayoutParams(layoutParams);
        bm.h3(new z24(this, onClickListener, (byte) 6), 500L);
    }

    public p64 getEndCloseView() {
        return this.a;
    }
}
