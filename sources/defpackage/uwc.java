package defpackage;

import android.view.animation.OvershootInterpolator;
public final class uwc implements Runnable {
    public final byte a;
    public final rwc b;

    public uwc(rwc rwcVar, byte b) {
        this.a = b;
        this.b = rwcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rwc rwcVar = this.b;
        switch (b) {
            case 0:
                rwcVar.animate().rotation(0.0f).setDuration(120L).start();
                return;
            default:
                rwcVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                return;
        }
    }
}
