package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class r3d extends AnimatorListenerAdapter {
    public final byte a;
    public final s3d b;

    public r3d(s3d s3dVar, byte b) {
        this.a = b;
        this.b = s3dVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s3d s3dVar = this.b;
        switch (b) {
            case 0:
                s3dVar.E = null;
                return;
            default:
                s3dVar.E = null;
                return;
        }
    }
}
