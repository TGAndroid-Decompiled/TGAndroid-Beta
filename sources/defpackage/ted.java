package defpackage;

import android.view.animation.OvershootInterpolator;
public final class ted implements Runnable {
    public final byte a;
    public final qed b;

    public ted(qed qedVar, byte b) {
        this.a = b;
        this.b = qedVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qed qedVar = this.b;
        switch (b) {
            case 0:
                qedVar.animate().rotation(0.0f).setDuration(120L).start();
                return;
            default:
                qedVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                return;
        }
    }
}
