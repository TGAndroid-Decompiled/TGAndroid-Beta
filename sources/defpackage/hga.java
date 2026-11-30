package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class hga extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final xga c;

    public hga(xga xgaVar, boolean z, byte b) {
        this.a = b;
        this.c = xgaVar;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        xga xgaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = xgaVar.O1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                if (animator.equals(xgaVar.y1)) {
                    xgaVar.y1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        xga xgaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = xgaVar.O1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        xgaVar.N1[0].setVisibility(4);
                    }
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = xgaVar.q1;
                if (animator.equals(xgaVar.y1)) {
                    if (!z) {
                        xgaVar.m1.setVisibility(4);
                        FrameLayout frameLayout2 = xgaVar.X1;
                        if (frameLayout2 != null && frameLayout == null) {
                            frameLayout2.setVisibility(4);
                        }
                        xgaVar.p1.setVisibility(4);
                    } else if (frameLayout != null) {
                        frameLayout.setVisibility(4);
                    }
                    xgaVar.y1 = null;
                    return;
                }
                return;
        }
    }
}
