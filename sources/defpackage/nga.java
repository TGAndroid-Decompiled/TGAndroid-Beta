package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class nga extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final dha c;

    public nga(dha dhaVar, boolean z, byte b) {
        this.a = b;
        this.c = dhaVar;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        dha dhaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = dhaVar.O1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                if (animator.equals(dhaVar.y1)) {
                    dhaVar.y1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        dha dhaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = dhaVar.O1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        dhaVar.N1[0].setVisibility(4);
                    }
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = dhaVar.q1;
                if (animator.equals(dhaVar.y1)) {
                    if (!z) {
                        dhaVar.m1.setVisibility(4);
                        FrameLayout frameLayout2 = dhaVar.X1;
                        if (frameLayout2 != null && frameLayout == null) {
                            frameLayout2.setVisibility(4);
                        }
                        dhaVar.p1.setVisibility(4);
                    } else if (frameLayout != null) {
                        frameLayout.setVisibility(4);
                    }
                    dhaVar.y1 = null;
                    return;
                }
                return;
        }
    }
}
