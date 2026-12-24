package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class twa extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final jxa c;

    public twa(jxa jxaVar, boolean z, byte b) {
        this.a = b;
        this.c = jxaVar;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        jxa jxaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = jxaVar.N1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                if (animator.equals(jxaVar.x1)) {
                    jxaVar.x1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        jxa jxaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = jxaVar.N1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        jxaVar.M1[0].setVisibility(4);
                    }
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = jxaVar.p1;
                if (animator.equals(jxaVar.x1)) {
                    if (!z) {
                        jxaVar.l1.setVisibility(4);
                        FrameLayout frameLayout2 = jxaVar.W1;
                        if (frameLayout2 != null && frameLayout == null) {
                            frameLayout2.setVisibility(4);
                        }
                        jxaVar.o1.setVisibility(4);
                    } else if (frameLayout != null) {
                        frameLayout.setVisibility(4);
                    }
                    jxaVar.x1 = null;
                    return;
                }
                return;
        }
    }
}
