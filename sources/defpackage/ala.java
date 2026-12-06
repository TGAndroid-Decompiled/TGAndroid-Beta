package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class ala extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final qla c;

    public ala(qla qlaVar, boolean z, byte b) {
        this.a = b;
        this.c = qlaVar;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        qla qlaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = qlaVar.K1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                if (animator.equals(qlaVar.u1)) {
                    qlaVar.u1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        qla qlaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = qlaVar.K1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        qlaVar.J1[0].setVisibility(4);
                    }
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = qlaVar.m1;
                if (animator.equals(qlaVar.u1)) {
                    if (!z) {
                        qlaVar.i1.setVisibility(4);
                        FrameLayout frameLayout2 = qlaVar.T1;
                        if (frameLayout2 != null && frameLayout == null) {
                            frameLayout2.setVisibility(4);
                        }
                        qlaVar.l1.setVisibility(4);
                    } else if (frameLayout != null) {
                        frameLayout.setVisibility(4);
                    }
                    qlaVar.u1 = null;
                    return;
                }
                return;
        }
    }
}
