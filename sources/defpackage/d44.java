package defpackage;

import android.animation.TimeInterpolator;
import android.app.Activity;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class d44 extends FrameLayout {
    public final c44 a;
    public final TransitionSet b;
    public boolean c;

    public d44(Activity activity) {
        super(activity);
        this.c = false;
        setWillNotDraw(false);
        c44 c44Var = new c44(activity);
        this.a = c44Var;
        addView(c44Var, rwe.e(52, 52, 5));
        TransitionSet transitionSet = new TransitionSet();
        this.b = transitionSet;
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new a6((byte) 1));
        transitionSet.setDuration(500L);
        transitionSet.setInterpolator((TimeInterpolator) v43.f);
    }

    public final void a(View.OnClickListener onClickListener, boolean z) {
        if (this.c) {
            return;
        }
        this.c = true;
        if (z) {
            TransitionManager.beginDelayedTransition(this, this.b);
        }
        c44 c44Var = this.a;
        c44Var.w = 255;
        c44Var.n = -1;
        c44Var.s = 0;
        c44Var.r = hl.M(8.0f);
        ViewGroup.LayoutParams layoutParams = c44Var.getLayoutParams();
        layoutParams.width = -1;
        c44Var.setLayoutParams(layoutParams);
        hl.e3(new hy3(this, onClickListener, (byte) 8), 500L);
    }

    public c44 getEndCloseView() {
        return this.a;
    }
}
