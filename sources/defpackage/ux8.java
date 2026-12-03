package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class ux8 implements hr5 {
    public final Runnable[] a;

    public ux8(Runnable[] runnableArr) {
        this.a = runnableArr;
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (imageReceiver.B()) {
            Runnable[] runnableArr = this.a;
            if (runnableArr[0] != null) {
                k79 y = imageReceiver.y();
                if (y == null) {
                    runnableArr[0].run();
                    runnableArr[0] = null;
                } else if (y.u()) {
                    y.B0 = new qj8(runnableArr, (byte) 17);
                } else {
                    runnableArr[0].run();
                    runnableArr[0] = null;
                }
            }
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override
    public final void H(int i, Drawable drawable) {
    }
}
