package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class aw8 implements rp5 {
    public final Runnable[] a;

    public aw8(Runnable[] runnableArr) {
        this.a = runnableArr;
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (imageReceiver.B()) {
            Runnable[] runnableArr = this.a;
            if (runnableArr[0] != null) {
                p59 y = imageReceiver.y();
                if (y == null) {
                    runnableArr[0].run();
                    runnableArr[0] = null;
                } else if (y.t()) {
                    y.B0 = new hk8(runnableArr, (byte) 14);
                } else {
                    runnableArr[0].run();
                    runnableArr[0] = null;
                }
            }
        }
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }
}
