package defpackage;

import android.view.animation.OvershootInterpolator;
public final class kvc implements Runnable {
    public final byte a;
    public final hvc b;

    public kvc(hvc hvcVar, byte b) {
        this.a = b;
        this.b = hvcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hvc hvcVar = this.b;
        switch (b) {
            case 0:
                hvcVar.animate().rotation(0.0f).setDuration(120L).start();
                return;
            default:
                hvcVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                return;
        }
    }
}
