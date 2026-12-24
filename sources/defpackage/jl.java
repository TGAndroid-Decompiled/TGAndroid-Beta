package defpackage;

import android.graphics.Bitmap;
import android.view.PixelCopy;
import java.util.concurrent.CountDownLatch;
public final class jl implements PixelCopy.OnPixelCopyFinishedListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public jl(Object obj, Object obj2, byte b) {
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
                vs0 vs0Var = (vs0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                vs0Var.getClass();
                if (i == 0) {
                    float f = 0.0f;
                    for (int i2 = 0; i2 < 16; i2++) {
                        for (int i3 = 0; i3 < 4; i3++) {
                            f += bm.B(bitmap.getPixel(i2, i3));
                        }
                    }
                    float f2 = f / 64.0f;
                    bitmap.recycle();
                    if (Math.abs(f2 - vs0Var.r) >= 0.02f) {
                        vs0Var.r = f2;
                        vs0Var.checkSystemBarColors();
                        return;
                    }
                    return;
                }
                return;
            default:
                as6 as6Var = (as6) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                as6Var.h = false;
                if (!as6Var.i && i == 0) {
                    as6Var.f = as6Var.e;
                    as6Var.e = bitmap2;
                    as6Var.a.run();
                    return;
                }
                return;
        }
    }
}
