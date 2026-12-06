package defpackage;

import android.view.animation.OvershootInterpolator;
public final class r0d implements Runnable {
    public final byte a;
    public final o0d b;

    public r0d(o0d o0dVar, byte b) {
        this.a = b;
        this.b = o0dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o0d o0dVar = this.b;
        switch (b) {
            case 0:
                o0dVar.animate().rotation(0.0f).setDuration(120L).start();
                return;
            default:
                o0dVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                return;
        }
    }
}
