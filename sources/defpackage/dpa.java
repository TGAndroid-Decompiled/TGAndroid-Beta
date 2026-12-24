package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class dpa extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final tpa c;

    public dpa(tpa tpaVar, boolean z, byte b) {
        this.a = b;
        this.c = tpaVar;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        tpa tpaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = tpaVar.K1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                if (animator.equals(tpaVar.u1)) {
                    tpaVar.u1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        tpa tpaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = tpaVar.K1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        tpaVar.J1[0].setVisibility(4);
                    }
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = tpaVar.m1;
                if (animator.equals(tpaVar.u1)) {
                    if (!z) {
                        tpaVar.i1.setVisibility(4);
                        FrameLayout frameLayout2 = tpaVar.T1;
                        if (frameLayout2 != null && frameLayout == null) {
                            frameLayout2.setVisibility(4);
                        }
                        tpaVar.l1.setVisibility(4);
                    } else if (frameLayout != null) {
                        frameLayout.setVisibility(4);
                    }
                    tpaVar.u1 = null;
                    return;
                }
                return;
        }
    }
}
