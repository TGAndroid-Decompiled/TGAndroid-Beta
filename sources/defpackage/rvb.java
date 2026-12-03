package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class rvb extends AnimatorListenerAdapter {
    public final byte a;
    public final mwb b;

    public rvb(mwb mwbVar, byte b) {
        this.a = b;
        this.b = mwbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mwb mwbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                mwbVar.z0.invalidate();
                mwbVar.y0[1].setVisibility(8);
                mwbVar.e2 = null;
                return;
            case 1:
                mwbVar.D0 = null;
                return;
            case 2:
                if (mwbVar.F0.getTag() == null) {
                    mwbVar.F0.setVisibility(4);
                }
                mwbVar.J0 = null;
                return;
            case 3:
                if (mwbVar.G0.getTag() == null) {
                    mwbVar.G0.setVisibility(4);
                }
                mwbVar.K0 = null;
                return;
            case 4:
                ii1 ii1Var = mwbVar.j2;
                if (ii1Var != null) {
                    if (ii1Var.getParent() != null) {
                        ((ViewGroup) mwbVar.j2.getParent()).removeView(mwbVar.j2);
                    }
                    mwbVar.j2 = null;
                }
                mwbVar.l2 = null;
                super.onAnimationEnd(animator);
                return;
            default:
                if (!mwbVar.r1.b()) {
                    mwbVar.T1.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
