package defpackage;

import android.view.animation.OvershootInterpolator;
public final class i3d implements Runnable {
    public final byte a;
    public final f3d b;

    public i3d(f3d f3dVar, byte b) {
        this.a = b;
        this.b = f3dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f3d f3dVar = this.b;
        switch (b) {
            case 0:
                f3dVar.animate().rotation(0.0f).setDuration(120L).start();
                return;
            default:
                f3dVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                return;
        }
    }
}
