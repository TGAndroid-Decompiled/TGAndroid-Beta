package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class pka extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final fla c;

    public pka(fla flaVar, boolean z, byte b) {
        this.a = b;
        this.c = flaVar;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        fla flaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = flaVar.K1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                if (animator.equals(flaVar.u1)) {
                    flaVar.u1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        fla flaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = flaVar.K1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        flaVar.J1[0].setVisibility(4);
                    }
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = flaVar.m1;
                if (animator.equals(flaVar.u1)) {
                    if (!z) {
                        flaVar.i1.setVisibility(4);
                        FrameLayout frameLayout2 = flaVar.T1;
                        if (frameLayout2 != null && frameLayout == null) {
                            frameLayout2.setVisibility(4);
                        }
                        flaVar.l1.setVisibility(4);
                    } else if (frameLayout != null) {
                        frameLayout.setVisibility(4);
                    }
                    flaVar.u1 = null;
                    return;
                }
                return;
        }
    }
}
