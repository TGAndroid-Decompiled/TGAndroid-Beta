package defpackage;

import android.view.animation.OvershootInterpolator;
public final class r1g implements Runnable {
    public final byte a;
    public final o1g b;

    public r1g(o1g o1gVar, byte b) {
        this.a = b;
        this.b = o1gVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o1g o1gVar = this.b;
        switch (b) {
            case 0:
                o1gVar.animate().rotation(0.0f).setDuration(120L).start();
                return;
            default:
                o1gVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                return;
        }
    }
}
