package defpackage;

import android.view.animation.OvershootInterpolator;
public final class o6d implements Runnable {
    public final byte a;
    public final l6d b;

    public o6d(l6d l6dVar, byte b) {
        this.a = b;
        this.b = l6dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l6d l6dVar = this.b;
        switch (b) {
            case 0:
                l6dVar.animate().rotation(0.0f).setDuration(120L).start();
                return;
            default:
                l6dVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                return;
        }
    }
}
