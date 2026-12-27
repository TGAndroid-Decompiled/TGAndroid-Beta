package defpackage;

import android.view.animation.OvershootInterpolator;
public final class lze implements Runnable {
    public final byte a;
    public final ize b;

    public lze(ize izeVar, byte b) {
        this.a = b;
        this.b = izeVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ize izeVar = this.b;
        switch (b) {
            case 0:
                izeVar.animate().rotation(0.0f).setDuration(120L).start();
                return;
            default:
                izeVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                return;
        }
    }
}
