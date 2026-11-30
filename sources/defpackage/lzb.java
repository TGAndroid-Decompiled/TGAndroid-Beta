package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lzb extends AnimatorListenerAdapter {
    public final byte a;
    public final mzb b;

    public lzb(mzb mzbVar, byte b) {
        this.a = b;
        this.b = mzbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mzb mzbVar = this.b;
        switch (b) {
            case 0:
                mzbVar.b.s.setVisibility(8);
                return;
            default:
                mzbVar.b.a.setVisibility(8);
                return;
        }
    }
}
