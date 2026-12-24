package defpackage;

import android.view.animation.OvershootInterpolator;
public final class dgd implements Runnable {
    public final byte a;
    public final agd b;

    public dgd(agd agdVar, byte b) {
        this.a = b;
        this.b = agdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        agd agdVar = this.b;
        switch (b) {
            case 0:
                agdVar.animate().rotation(0.0f).setDuration(120L).start();
                return;
            default:
                agdVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                return;
        }
    }
}
