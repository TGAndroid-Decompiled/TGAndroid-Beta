package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import org.telegram.ui.m;
public final class ad8 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final m c;

    public ad8(m mVar, boolean z, byte b) {
        this.a = b;
        this.c = mVar;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        m mVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = mVar.w;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    mVar.w = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = mVar.w;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    mVar.w = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        m mVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = mVar.w;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        mVar.r.setVisibility(4);
                        return;
                    } else {
                        mVar.n.getContentView().setVisibility(4);
                        return;
                    }
                }
                return;
            default:
                AnimatorSet animatorSet2 = mVar.w;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        mVar.s.setVisibility(4);
                        return;
                    } else {
                        mVar.Y.setVisibility(4);
                        return;
                    }
                }
                return;
        }
    }
}
