package defpackage;

import android.view.animation.OvershootInterpolator;
public final class b1d implements Runnable {
    public final byte a;
    public final y0d b;

    public b1d(y0d y0dVar, byte b) {
        this.a = b;
        this.b = y0dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y0d y0dVar = this.b;
        switch (b) {
            case 0:
                y0dVar.animate().rotation(0.0f).setDuration(120L).start();
                return;
            default:
                y0dVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                return;
        }
    }
}
