package defpackage;

import android.animation.TimeInterpolator;
import android.app.Activity;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class pa4 extends FrameLayout {
    public final oa4 a;
    public final TransitionSet b;
    public boolean c;

    public pa4(Activity activity) {
        super(activity);
        this.c = false;
        setWillNotDraw(false);
        oa4 oa4Var = new oa4(activity);
        this.a = oa4Var;
        addView(oa4Var, tzg.e(52, 52, 5));
        TransitionSet transitionSet = new TransitionSet();
        this.b = transitionSet;
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new a6((byte) 1));
        transitionSet.setDuration(500L);
        transitionSet.setInterpolator((TimeInterpolator) d93.f);
    }

    public final void a(View.OnClickListener onClickListener, boolean z) {
        if (this.c) {
            return;
        }
        this.c = true;
        if (z) {
            TransitionManager.beginDelayedTransition(this, this.b);
        }
        oa4 oa4Var = this.a;
        oa4Var.w = 255;
        oa4Var.n = -1;
        oa4Var.s = 0;
        oa4Var.r = an.M(8.0f);
        ViewGroup.LayoutParams layoutParams = oa4Var.getLayoutParams();
        layoutParams.width = -1;
        oa4Var.setLayoutParams(layoutParams);
        an.i3(new e34(this, onClickListener, (byte) 9), 500L);
    }

    public oa4 getEndCloseView() {
        return this.a;
    }
}
