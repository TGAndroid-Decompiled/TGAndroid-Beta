package defpackage;

import android.view.animation.OvershootInterpolator;
public final class qdd implements Runnable {
    public final byte a;
    public final mdd b;

    public qdd(mdd mddVar, byte b) {
        this.a = b;
        this.b = mddVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mdd mddVar = this.b;
        switch (b) {
            case 0:
                mddVar.animate().rotation(0.0f).setDuration(120L).start();
                return;
            default:
                mddVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                return;
        }
    }
}
