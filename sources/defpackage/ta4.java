package defpackage;

import android.animation.TimeInterpolator;
import android.app.Activity;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class ta4 extends FrameLayout {
    public final sa4 a;
    public final TransitionSet b;
    public boolean c;

    public ta4(Activity activity) {
        super(activity);
        this.c = false;
        setWillNotDraw(false);
        sa4 sa4Var = new sa4(activity);
        this.a = sa4Var;
        addView(sa4Var, eff.e(52, 52, 5));
        TransitionSet transitionSet = new TransitionSet();
        this.b = transitionSet;
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new a6((byte) 1));
        transitionSet.setDuration(500L);
        transitionSet.setInterpolator((TimeInterpolator) k93.f);
    }

    public final void a(View.OnClickListener onClickListener, boolean z) {
        if (this.c) {
            return;
        }
        this.c = true;
        if (z) {
            TransitionManager.beginDelayedTransition(this, this.b);
        }
        sa4 sa4Var = this.a;
        sa4Var.w = 255;
        sa4Var.n = -1;
        sa4Var.s = 0;
        sa4Var.r = cn.M(8.0f);
        ViewGroup.LayoutParams layoutParams = sa4Var.getLayoutParams();
        layoutParams.width = -1;
        sa4Var.setLayoutParams(layoutParams);
        cn.h3(new h34(this, onClickListener, (byte) 9), 500L);
    }

    public sa4 getEndCloseView() {
        return this.a;
    }
}
