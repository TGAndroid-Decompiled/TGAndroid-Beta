package defpackage;

import android.graphics.Bitmap;
import android.view.PixelCopy;
import java.util.concurrent.CountDownLatch;
public final class cl implements PixelCopy.OnPixelCopyFinishedListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public cl(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onPixelCopyFinished(int i) {
        boolean z;
        switch (this.a) {
            case 0:
                boolean[] zArr = (boolean[]) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                zArr[0] = z;
                countDownLatch.countDown();
                return;
            case 1:
                us0 us0Var = (us0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                us0Var.getClass();
                if (i == 0) {
                    float f = 0.0f;
                    for (int i2 = 0; i2 < 16; i2++) {
                        for (int i3 = 0; i3 < 4; i3++) {
                            f += ul.B(bitmap.getPixel(i2, i3));
                        }
                    }
                    float f2 = f / 64.0f;
                    bitmap.recycle();
                    if (Math.abs(f2 - us0Var.r) >= 0.02f) {
                        us0Var.r = f2;
                        us0Var.checkSystemBarColors();
                        return;
                    }
                    return;
                }
                return;
            default:
                ap6 ap6Var = (ap6) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                ap6Var.h = false;
                if (!ap6Var.i && i == 0) {
                    ap6Var.f = ap6Var.e;
                    ap6Var.e = bitmap2;
                    ap6Var.a.run();
                    return;
                }
                return;
        }
    }
}
