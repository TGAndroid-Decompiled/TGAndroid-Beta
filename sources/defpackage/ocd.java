package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ocd extends AnimatorListenerAdapter {
    public final byte a;
    public final pcd b;

    public ocd(pcd pcdVar, byte b) {
        this.a = b;
        this.b = pcdVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pcd pcdVar = this.b;
        switch (b) {
            case 0:
                pcdVar.E = null;
                return;
            default:
                pcdVar.E = null;
                return;
        }
    }
}
