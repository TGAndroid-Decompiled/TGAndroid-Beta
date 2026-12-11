package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class pla extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final gma c;

    public pla(gma gmaVar, boolean z, byte b) {
        this.a = b;
        this.c = gmaVar;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        gma gmaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = gmaVar.K1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                if (animator.equals(gmaVar.u1)) {
                    gmaVar.u1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        gma gmaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = gmaVar.K1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        gmaVar.J1[0].setVisibility(4);
                    }
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = gmaVar.m1;
                if (animator.equals(gmaVar.u1)) {
                    if (!z) {
                        gmaVar.i1.setVisibility(4);
                        FrameLayout frameLayout2 = gmaVar.T1;
                        if (frameLayout2 != null && frameLayout == null) {
                            frameLayout2.setVisibility(4);
                        }
                        gmaVar.l1.setVisibility(4);
                    } else if (frameLayout != null) {
                        frameLayout.setVisibility(4);
                    }
                    gmaVar.u1 = null;
                    return;
                }
                return;
        }
    }
}
