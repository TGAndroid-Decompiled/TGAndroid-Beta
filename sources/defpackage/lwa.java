package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class lwa extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final bxa c;

    public lwa(bxa bxaVar, boolean z, byte b) {
        this.a = b;
        this.c = bxaVar;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        bxa bxaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = bxaVar.N1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                if (animator.equals(bxaVar.x1)) {
                    bxaVar.x1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        bxa bxaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = bxaVar.N1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        bxaVar.M1[0].setVisibility(4);
                    }
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = bxaVar.p1;
                if (animator.equals(bxaVar.x1)) {
                    if (!z) {
                        bxaVar.l1.setVisibility(4);
                        FrameLayout frameLayout2 = bxaVar.W1;
                        if (frameLayout2 != null && frameLayout == null) {
                            frameLayout2.setVisibility(4);
                        }
                        bxaVar.o1.setVisibility(4);
                    } else if (frameLayout != null) {
                        frameLayout.setVisibility(4);
                    }
                    bxaVar.x1 = null;
                    return;
                }
                return;
        }
    }
}
