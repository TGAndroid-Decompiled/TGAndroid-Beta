package defpackage;

import android.view.animation.OvershootInterpolator;
public final class g3d implements Runnable {
    public final byte a;
    public final d3d b;

    public g3d(d3d d3dVar, byte b) {
        this.a = b;
        this.b = d3dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d3d d3dVar = this.b;
        switch (b) {
            case 0:
                d3dVar.animate().rotation(0.0f).setDuration(120L).start();
                return;
            default:
                d3dVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                return;
        }
    }
}
