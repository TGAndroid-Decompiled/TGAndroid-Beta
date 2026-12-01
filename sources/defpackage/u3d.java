package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class u3d extends AnimatorListenerAdapter {
    public final byte a;
    public final v3d b;

    public u3d(v3d v3dVar, byte b) {
        this.a = b;
        this.b = v3dVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v3d v3dVar = this.b;
        switch (b) {
            case 0:
                v3dVar.E = null;
                return;
            default:
                v3dVar.E = null;
                return;
        }
    }
}
