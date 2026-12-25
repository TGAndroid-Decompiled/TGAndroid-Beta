package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class tva extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final jwa c;

    public tva(jwa jwaVar, boolean z, byte b) {
        this.a = b;
        this.c = jwaVar;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        jwa jwaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = jwaVar.N1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                if (animator.equals(jwaVar.x1)) {
                    jwaVar.x1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        jwa jwaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = jwaVar.N1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        jwaVar.M1[0].setVisibility(4);
                    }
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = jwaVar.p1;
                if (animator.equals(jwaVar.x1)) {
                    if (!z) {
                        jwaVar.l1.setVisibility(4);
                        FrameLayout frameLayout2 = jwaVar.W1;
                        if (frameLayout2 != null && frameLayout == null) {
                            frameLayout2.setVisibility(4);
                        }
                        jwaVar.o1.setVisibility(4);
                    } else if (frameLayout != null) {
                        frameLayout.setVisibility(4);
                    }
                    jwaVar.x1 = null;
                    return;
                }
                return;
        }
    }
}
