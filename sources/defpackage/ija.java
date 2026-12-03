package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class ija extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final yja c;

    public ija(yja yjaVar, boolean z, byte b) {
        this.a = b;
        this.c = yjaVar;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        yja yjaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = yjaVar.K1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                if (animator.equals(yjaVar.u1)) {
                    yjaVar.u1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        yja yjaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = yjaVar.K1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        yjaVar.J1[0].setVisibility(4);
                    }
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = yjaVar.m1;
                if (animator.equals(yjaVar.u1)) {
                    if (!z) {
                        yjaVar.i1.setVisibility(4);
                        FrameLayout frameLayout2 = yjaVar.T1;
                        if (frameLayout2 != null && frameLayout == null) {
                            frameLayout2.setVisibility(4);
                        }
                        yjaVar.l1.setVisibility(4);
                    } else if (frameLayout != null) {
                        frameLayout.setVisibility(4);
                    }
                    yjaVar.u1 = null;
                    return;
                }
                return;
        }
    }
}
