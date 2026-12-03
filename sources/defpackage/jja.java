package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class jja extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final zja c;

    public jja(zja zjaVar, boolean z, byte b) {
        this.a = b;
        this.c = zjaVar;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        zja zjaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = zjaVar.K1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                if (animator.equals(zjaVar.u1)) {
                    zjaVar.u1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        zja zjaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = zjaVar.K1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        zjaVar.J1[0].setVisibility(4);
                    }
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = zjaVar.m1;
                if (animator.equals(zjaVar.u1)) {
                    if (!z) {
                        zjaVar.i1.setVisibility(4);
                        FrameLayout frameLayout2 = zjaVar.T1;
                        if (frameLayout2 != null && frameLayout == null) {
                            frameLayout2.setVisibility(4);
                        }
                        zjaVar.l1.setVisibility(4);
                    } else if (frameLayout != null) {
                        frameLayout.setVisibility(4);
                    }
                    zjaVar.u1 = null;
                    return;
                }
                return;
        }
    }
}
