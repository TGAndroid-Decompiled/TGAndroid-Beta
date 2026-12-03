package defpackage;

import android.animation.TimeInterpolator;
import android.app.Activity;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class u54 extends FrameLayout {
    public final t54 a;
    public final TransitionSet b;
    public boolean c;

    public u54(Activity activity) {
        super(activity);
        this.c = false;
        setWillNotDraw(false);
        t54 t54Var = new t54(activity);
        this.a = t54Var;
        addView(t54Var, sye.e(52, 52, 5));
        TransitionSet transitionSet = new TransitionSet();
        this.b = transitionSet;
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new a6((byte) 1));
        transitionSet.setDuration(500L);
        transitionSet.setInterpolator((TimeInterpolator) j63.f);
    }

    public final void a(View.OnClickListener onClickListener, boolean z) {
        if (this.c) {
            return;
        }
        this.c = true;
        if (z) {
            TransitionManager.beginDelayedTransition(this, this.b);
        }
        t54 t54Var = this.a;
        t54Var.w = 255;
        t54Var.n = -1;
        t54Var.s = 0;
        t54Var.r = ol.M(8.0f);
        ViewGroup.LayoutParams layoutParams = t54Var.getLayoutParams();
        layoutParams.width = -1;
        t54Var.setLayoutParams(layoutParams);
        ol.e3(new c24(this, onClickListener, (byte) 7), 500L);
    }

    public t54 getEndCloseView() {
        return this.a;
    }
}
