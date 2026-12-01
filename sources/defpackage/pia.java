package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class pia extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final fja c;

    public pia(fja fjaVar, boolean z, byte b) {
        this.a = b;
        this.c = fjaVar;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        fja fjaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = fjaVar.K1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                if (animator.equals(fjaVar.u1)) {
                    fjaVar.u1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        fja fjaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = fjaVar.K1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        fjaVar.J1[0].setVisibility(4);
                    }
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = fjaVar.m1;
                if (animator.equals(fjaVar.u1)) {
                    if (!z) {
                        fjaVar.i1.setVisibility(4);
                        FrameLayout frameLayout2 = fjaVar.T1;
                        if (frameLayout2 != null && frameLayout == null) {
                            frameLayout2.setVisibility(4);
                        }
                        fjaVar.l1.setVisibility(4);
                    } else if (frameLayout != null) {
                        frameLayout.setVisibility(4);
                    }
                    fjaVar.u1 = null;
                    return;
                }
                return;
        }
    }
}
