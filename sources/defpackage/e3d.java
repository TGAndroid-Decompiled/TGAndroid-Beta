package defpackage;

import android.view.animation.OvershootInterpolator;
public final class e3d implements Runnable {
    public final byte a;
    public final b3d b;

    public e3d(b3d b3dVar, byte b) {
        this.a = b;
        this.b = b3dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b3d b3dVar = this.b;
        switch (b) {
            case 0:
                b3dVar.animate().rotation(0.0f).setDuration(120L).start();
                return;
            default:
                b3dVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                return;
        }
    }
}
