package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class dna extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final una c;

    public dna(una unaVar, boolean z, byte b) {
        this.a = b;
        this.c = unaVar;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        una unaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = unaVar.K1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                if (animator.equals(unaVar.u1)) {
                    unaVar.u1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        una unaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = unaVar.K1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        unaVar.J1[0].setVisibility(4);
                    }
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = unaVar.m1;
                if (animator.equals(unaVar.u1)) {
                    if (!z) {
                        unaVar.i1.setVisibility(4);
                        FrameLayout frameLayout2 = unaVar.T1;
                        if (frameLayout2 != null && frameLayout == null) {
                            frameLayout2.setVisibility(4);
                        }
                        unaVar.l1.setVisibility(4);
                    } else if (frameLayout != null) {
                        frameLayout.setVisibility(4);
                    }
                    unaVar.u1 = null;
                    return;
                }
                return;
        }
    }
}
