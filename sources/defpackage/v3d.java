package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class v3d extends AnimatorListenerAdapter {
    public final byte a;
    public final w3d b;

    public v3d(w3d w3dVar, byte b) {
        this.a = b;
        this.b = w3dVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w3d w3dVar = this.b;
        switch (b) {
            case 0:
                w3dVar.E = null;
                return;
            default:
                w3dVar.E = null;
                return;
        }
    }
}
