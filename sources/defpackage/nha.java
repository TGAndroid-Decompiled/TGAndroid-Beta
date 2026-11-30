package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class nha extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final dia c;

    public nha(dia diaVar, boolean z, byte b) {
        this.a = b;
        this.c = diaVar;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        dia diaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = diaVar.O1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                if (animator.equals(diaVar.y1)) {
                    diaVar.y1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        dia diaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = diaVar.O1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        diaVar.N1[0].setVisibility(4);
                    }
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = diaVar.q1;
                if (animator.equals(diaVar.y1)) {
                    if (!z) {
                        diaVar.m1.setVisibility(4);
                        FrameLayout frameLayout2 = diaVar.X1;
                        if (frameLayout2 != null && frameLayout == null) {
                            frameLayout2.setVisibility(4);
                        }
                        diaVar.p1.setVisibility(4);
                    } else if (frameLayout != null) {
                        frameLayout.setVisibility(4);
                    }
                    diaVar.y1 = null;
                    return;
                }
                return;
        }
    }
}
