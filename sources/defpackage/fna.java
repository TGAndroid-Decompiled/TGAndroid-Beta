package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class fna extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final wna c;

    public fna(wna wnaVar, boolean z, byte b) {
        this.a = b;
        this.c = wnaVar;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        wna wnaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = wnaVar.K1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                if (animator.equals(wnaVar.u1)) {
                    wnaVar.u1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        wna wnaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = wnaVar.K1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        wnaVar.J1[0].setVisibility(4);
                    }
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = wnaVar.m1;
                if (animator.equals(wnaVar.u1)) {
                    if (!z) {
                        wnaVar.i1.setVisibility(4);
                        FrameLayout frameLayout2 = wnaVar.T1;
                        if (frameLayout2 != null && frameLayout == null) {
                            frameLayout2.setVisibility(4);
                        }
                        wnaVar.l1.setVisibility(4);
                    } else if (frameLayout != null) {
                        frameLayout.setVisibility(4);
                    }
                    wnaVar.u1 = null;
                    return;
                }
                return;
        }
    }
}
