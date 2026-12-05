package defpackage;

import android.animation.TimeInterpolator;
import android.app.Activity;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class v54 extends FrameLayout {
    public final u54 a;
    public final TransitionSet b;
    public boolean c;

    public v54(Activity activity) {
        super(activity);
        this.c = false;
        setWillNotDraw(false);
        u54 u54Var = new u54(activity);
        this.a = u54Var;
        addView(u54Var, j0f.e(52, 52, 5));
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
        u54 u54Var = this.a;
        u54Var.w = 255;
        u54Var.n = -1;
        u54Var.s = 0;
        u54Var.r = pl.M(8.0f);
        ViewGroup.LayoutParams layoutParams = u54Var.getLayoutParams();
        layoutParams.width = -1;
        u54Var.setLayoutParams(layoutParams);
        pl.f3(new d24(this, onClickListener, (byte) 7), 500L);
    }

    public u54 getEndCloseView() {
        return this.a;
    }
}
