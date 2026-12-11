package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class l09 implements at5 {
    public final Runnable[] a;

    public l09(Runnable[] runnableArr) {
        this.a = runnableArr;
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (imageReceiver.B()) {
            Runnable[] runnableArr = this.a;
            if (runnableArr[0] != null) {
                z99 y = imageReceiver.y();
                if (y == null) {
                    runnableArr[0].run();
                    runnableArr[0] = null;
                } else if (y.u()) {
                    y.B0 = new ok8(runnableArr, (byte) 25);
                } else {
                    runnableArr[0].run();
                    runnableArr[0] = null;
                }
            }
        }
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override
    public final void y0(int i, Drawable drawable) {
    }
}
