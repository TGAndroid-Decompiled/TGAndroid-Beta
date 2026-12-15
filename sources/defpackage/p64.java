package defpackage;

import android.animation.TimeInterpolator;
import android.app.Activity;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class p64 extends FrameLayout {
    public final o64 a;
    public final TransitionSet b;
    public boolean c;

    public p64(Activity activity) {
        super(activity);
        this.c = false;
        setWillNotDraw(false);
        o64 o64Var = new o64(activity);
        this.a = o64Var;
        addView(o64Var, x2f.e(52, 52, 5));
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
        o64 o64Var = this.a;
        o64Var.w = 255;
        o64Var.n = -1;
        o64Var.s = 0;
        o64Var.r = bm.M(8.0f);
        ViewGroup.LayoutParams layoutParams = o64Var.getLayoutParams();
        layoutParams.width = -1;
        o64Var.setLayoutParams(layoutParams);
        bm.g3(new x24(this, onClickListener, (byte) 6), 500L);
    }

    public o64 getEndCloseView() {
        return this.a;
    }
}
