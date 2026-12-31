package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class mx8 implements xq5 {
    public final Runnable[] a;

    public mx8(Runnable[] runnableArr) {
        this.a = runnableArr;
    }

    @Override
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (imageReceiver.A()) {
            Runnable[] runnableArr = this.a;
            if (runnableArr[0] != null) {
                a79 x = imageReceiver.x();
                if (x == null) {
                    runnableArr[0].run();
                    runnableArr[0] = null;
                } else if (x.u()) {
                    x.C0 = new nv8(runnableArr, (byte) 5);
                } else {
                    runnableArr[0].run();
                    runnableArr[0] = null;
                }
            }
        }
    }

    @Override
    public final void I(ImageReceiver imageReceiver) {
    }

    @Override
    public final void t0(int i, Drawable drawable) {
    }
}
