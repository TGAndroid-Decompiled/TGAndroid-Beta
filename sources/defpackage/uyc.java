package defpackage;

import android.view.animation.OvershootInterpolator;
public final class uyc implements Runnable {
    public final byte a;
    public final ryc b;

    public uyc(ryc rycVar, byte b) {
        this.a = b;
        this.b = rycVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ryc rycVar = this.b;
        switch (b) {
            case 0:
                rycVar.animate().rotation(0.0f).setDuration(120L).start();
                return;
            default:
                rycVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                return;
        }
    }
}
