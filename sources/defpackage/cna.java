package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class cna extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final tna c;

    public cna(tna tnaVar, boolean z, byte b) {
        this.a = b;
        this.c = tnaVar;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        tna tnaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = tnaVar.K1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                if (animator.equals(tnaVar.u1)) {
                    tnaVar.u1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        tna tnaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = tnaVar.K1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        tnaVar.J1[0].setVisibility(4);
                    }
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = tnaVar.m1;
                if (animator.equals(tnaVar.u1)) {
                    if (!z) {
                        tnaVar.i1.setVisibility(4);
                        FrameLayout frameLayout2 = tnaVar.T1;
                        if (frameLayout2 != null && frameLayout == null) {
                            frameLayout2.setVisibility(4);
                        }
                        tnaVar.l1.setVisibility(4);
                    } else if (frameLayout != null) {
                        frameLayout.setVisibility(4);
                    }
                    tnaVar.u1 = null;
                    return;
                }
                return;
        }
    }
}
