package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class mo7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a = 1;
    public final boolean b;
    public final FrameLayout c;
    public final Object d;

    public mo7(ya4 ya4Var, s67 s67Var, boolean z) {
        this.c = ya4Var;
        this.d = s67Var;
        this.b = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.d;
        boolean z = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                ya4 ya4Var = (ya4) frameLayout;
                if (ya4Var.getMessage() == ((s67) obj)) {
                    ya4Var.o(z, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                    return;
                }
                return;
            default:
                ((hg8) frameLayout).i(z, (uu2) obj, valueAnimator);
                return;
        }
    }

    public mo7(hg8 hg8Var, boolean z, uu2 uu2Var) {
        this.c = hg8Var;
        this.b = z;
        this.d = uu2Var;
    }
}
