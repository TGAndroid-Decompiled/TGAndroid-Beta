package defpackage;

import android.view.animation.OvershootInterpolator;
public final class tvc implements Runnable {
    public final byte a;
    public final qvc b;

    public tvc(qvc qvcVar, byte b) {
        this.a = b;
        this.b = qvcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qvc qvcVar = this.b;
        switch (b) {
            case 0:
                qvcVar.animate().rotation(0.0f).setDuration(120L).start();
                return;
            default:
                qvcVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                return;
        }
    }
}
