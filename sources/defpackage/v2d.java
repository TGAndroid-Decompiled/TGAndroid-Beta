package defpackage;

import android.view.animation.OvershootInterpolator;
public final class v2d implements Runnable {
    public final byte a;
    public final s2d b;

    public v2d(s2d s2dVar, byte b) {
        this.a = b;
        this.b = s2dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s2d s2dVar = this.b;
        switch (b) {
            case 0:
                s2dVar.animate().rotation(0.0f).setDuration(120L).start();
                return;
            default:
                s2dVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                return;
        }
    }
}
