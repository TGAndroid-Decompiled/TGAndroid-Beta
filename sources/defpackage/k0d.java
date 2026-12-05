package defpackage;

import android.view.animation.OvershootInterpolator;
public final class k0d implements Runnable {
    public final byte a;
    public final h0d b;

    public k0d(h0d h0dVar, byte b) {
        this.a = b;
        this.b = h0dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h0d h0dVar = this.b;
        switch (b) {
            case 0:
                h0dVar.animate().rotation(0.0f).setDuration(120L).start();
                return;
            default:
                h0dVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                return;
        }
    }
}
