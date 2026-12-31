package defpackage;

import android.animation.TimeInterpolator;
import android.app.Activity;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class c54 extends FrameLayout {
    public final b54 a;
    public final TransitionSet b;
    public boolean c;

    public c54(Activity activity) {
        super(activity);
        this.c = false;
        setWillNotDraw(false);
        b54 b54Var = new b54(activity);
        this.a = b54Var;
        addView(b54Var, g2i.e(52, 52, 5));
        TransitionSet transitionSet = new TransitionSet();
        this.b = transitionSet;
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new b6((byte) 1));
        transitionSet.setDuration(500L);
        transitionSet.setInterpolator((TimeInterpolator) t43.f);
    }

    public final void a(View.OnClickListener onClickListener, boolean z) {
        if (this.c) {
            return;
        }
        this.c = true;
        if (z) {
            TransitionManager.beginDelayedTransition(this, this.b);
        }
        b54 b54Var = this.a;
        b54Var.w = 255;
        b54Var.n = -1;
        b54Var.s = 0;
        b54Var.r = pm.M(8.0f);
        ViewGroup.LayoutParams layoutParams = b54Var.getLayoutParams();
        layoutParams.width = -1;
        b54Var.setLayoutParams(layoutParams);
        pm.i3(new ly3(this, onClickListener, (byte) 9), 500L);
    }

    public b54 getEndCloseView() {
        return this.a;
    }
}
