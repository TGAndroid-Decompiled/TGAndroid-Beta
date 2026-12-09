package defpackage;

import android.view.animation.OvershootInterpolator;
public final class k1d implements Runnable {
    public final byte a;
    public final h1d b;

    public k1d(h1d h1dVar, byte b) {
        this.a = b;
        this.b = h1dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h1d h1dVar = this.b;
        switch (b) {
            case 0:
                h1dVar.animate().rotation(0.0f).setDuration(120L).start();
                return;
            default:
                h1dVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                return;
        }
    }
}
