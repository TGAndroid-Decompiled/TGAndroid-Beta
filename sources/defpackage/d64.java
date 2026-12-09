package defpackage;

import android.animation.TimeInterpolator;
import android.app.Activity;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class d64 extends FrameLayout {
    public final c64 a;
    public final TransitionSet b;
    public boolean c;

    public d64(Activity activity) {
        super(activity);
        this.c = false;
        setWillNotDraw(false);
        c64 c64Var = new c64(activity);
        this.a = c64Var;
        addView(c64Var, k1f.e(52, 52, 5));
        TransitionSet transitionSet = new TransitionSet();
        this.b = transitionSet;
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new a6((byte) 1));
        transitionSet.setDuration(500L);
        transitionSet.setInterpolator((TimeInterpolator) t63.f);
    }

    public final void a(View.OnClickListener onClickListener, boolean z) {
        if (this.c) {
            return;
        }
        this.c = true;
        if (z) {
            TransitionManager.beginDelayedTransition(this, this.b);
        }
        c64 c64Var = this.a;
        c64Var.w = 255;
        c64Var.n = -1;
        c64Var.s = 0;
        c64Var.r = bm.M(8.0f);
        ViewGroup.LayoutParams layoutParams = c64Var.getLayoutParams();
        layoutParams.width = -1;
        c64Var.setLayoutParams(layoutParams);
        bm.g3(new i04(this, onClickListener, (byte) 8), 500L);
    }

    public c64 getEndCloseView() {
        return this.a;
    }
}
