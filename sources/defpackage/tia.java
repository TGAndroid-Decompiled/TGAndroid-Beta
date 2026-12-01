package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class tia extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final jja c;

    public tia(jja jjaVar, boolean z, byte b) {
        this.a = b;
        this.c = jjaVar;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        jja jjaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = jjaVar.K1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                if (animator.equals(jjaVar.u1)) {
                    jjaVar.u1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        jja jjaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = jjaVar.K1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        jjaVar.J1[0].setVisibility(4);
                    }
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = jjaVar.m1;
                if (animator.equals(jjaVar.u1)) {
                    if (!z) {
                        jjaVar.i1.setVisibility(4);
                        FrameLayout frameLayout2 = jjaVar.T1;
                        if (frameLayout2 != null && frameLayout == null) {
                            frameLayout2.setVisibility(4);
                        }
                        jjaVar.l1.setVisibility(4);
                    } else if (frameLayout != null) {
                        frameLayout.setVisibility(4);
                    }
                    jjaVar.u1 = null;
                    return;
                }
                return;
        }
    }
}
