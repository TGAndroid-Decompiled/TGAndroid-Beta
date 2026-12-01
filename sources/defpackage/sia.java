package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class sia extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final ija c;

    public sia(ija ijaVar, boolean z, byte b) {
        this.a = b;
        this.c = ijaVar;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        ija ijaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = ijaVar.K1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                if (animator.equals(ijaVar.u1)) {
                    ijaVar.u1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        ija ijaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = ijaVar.K1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        ijaVar.J1[0].setVisibility(4);
                    }
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = ijaVar.m1;
                if (animator.equals(ijaVar.u1)) {
                    if (!z) {
                        ijaVar.i1.setVisibility(4);
                        FrameLayout frameLayout2 = ijaVar.T1;
                        if (frameLayout2 != null && frameLayout == null) {
                            frameLayout2.setVisibility(4);
                        }
                        ijaVar.l1.setVisibility(4);
                    } else if (frameLayout != null) {
                        frameLayout.setVisibility(4);
                    }
                    ijaVar.u1 = null;
                    return;
                }
                return;
        }
    }
}
