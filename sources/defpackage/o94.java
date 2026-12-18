package defpackage;

import android.animation.TimeInterpolator;
import android.app.Activity;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class o94 extends FrameLayout {
    public final n94 a;
    public final TransitionSet b;
    public boolean c;

    public o94(Activity activity) {
        super(activity);
        this.c = false;
        setWillNotDraw(false);
        n94 n94Var = new n94(activity);
        this.a = n94Var;
        addView(n94Var, zdf.e(52, 52, 5));
        TransitionSet transitionSet = new TransitionSet();
        this.b = transitionSet;
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new a6((byte) 1));
        transitionSet.setDuration(500L);
        transitionSet.setInterpolator((TimeInterpolator) i83.f);
    }

    public final void a(View.OnClickListener onClickListener, boolean z) {
        if (this.c) {
            return;
        }
        this.c = true;
        if (z) {
            TransitionManager.beginDelayedTransition(this, this.b);
        }
        n94 n94Var = this.a;
        n94Var.w = 255;
        n94Var.n = -1;
        n94Var.s = 0;
        n94Var.r = cm.M(8.0f);
        ViewGroup.LayoutParams layoutParams = n94Var.getLayoutParams();
        layoutParams.width = -1;
        n94Var.setLayoutParams(layoutParams);
        cm.g3(new s34(this, onClickListener, (byte) 8), 500L);
    }

    public n94 getEndCloseView() {
        return this.a;
    }
}
