package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class bma extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final rma c;

    public bma(rma rmaVar, boolean z, byte b) {
        this.a = b;
        this.c = rmaVar;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        rma rmaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = rmaVar.N1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                if (animator.equals(rmaVar.x1)) {
                    rmaVar.x1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        rma rmaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = rmaVar.N1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        rmaVar.M1[0].setVisibility(4);
                    }
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = rmaVar.p1;
                if (animator.equals(rmaVar.x1)) {
                    if (!z) {
                        rmaVar.l1.setVisibility(4);
                        FrameLayout frameLayout2 = rmaVar.W1;
                        if (frameLayout2 != null && frameLayout == null) {
                            frameLayout2.setVisibility(4);
                        }
                        rmaVar.o1.setVisibility(4);
                    } else if (frameLayout != null) {
                        frameLayout.setVisibility(4);
                    }
                    rmaVar.x1 = null;
                    return;
                }
                return;
        }
    }
}
