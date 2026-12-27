package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;
public final class sn0 implements Runnable {
    public boolean a;
    public int b;
    public int c;
    public final tn0 d;

    public sn0(tn0 tn0Var) {
        this.d = tn0Var;
    }

    @Override
    public final void run() {
        int i;
        Bitmap bitmap;
        tn0 tn0Var = this.d;
        Paint paint = tn0Var.w;
        if (tn0Var.f == null) {
            tn0Var.f = new Bitmap[2];
            tn0Var.i = new Canvas[2];
        }
        int i2 = (int) (this.b / 15.0f);
        for (int i3 = 0; i3 < 2; i3++) {
            if (i3 == 0) {
                i = tn0Var.s;
            } else {
                i = this.c;
            }
            int i4 = (int) (i / 15.0f);
            Bitmap bitmap2 = tn0Var.f[i3];
            if (bitmap2 != null && ((bitmap2.getHeight() != i4 || tn0Var.f[i3].getWidth() != i2) && (bitmap = tn0Var.f[i3]) != null)) {
                bitmap.recycle();
                tn0Var.f[i3] = null;
            }
            System.currentTimeMillis();
            Bitmap[] bitmapArr = tn0Var.f;
            if (bitmapArr[i3] == null) {
                try {
                    bitmapArr[i3] = Bitmap.createBitmap(i2, i4, Bitmap.Config.ARGB_8888);
                    tn0Var.i[i3] = new Canvas(tn0Var.f[i3]);
                    tn0Var.i[i3].scale(i2 / tn0Var.e[i3].getWidth(), i4 / tn0Var.e[i3].getHeight());
                } catch (Throwable th) {
                    mk4.g(th, true);
                }
            }
            Bitmap[] bitmapArr2 = tn0Var.f;
            if (i3 == 1) {
                bitmapArr2[i3].eraseColor(ord.u0(ord.X5, tn0Var.y));
            } else {
                bitmapArr2[i3].eraseColor(0);
            }
            paint.setAlpha(255);
            Utilities.stackBlurBitmap(tn0Var.e[i3], 15);
            Canvas canvas = tn0Var.i[i3];
            if (canvas != null) {
                canvas.drawBitmap(tn0Var.e[i3], 0.0f, 0.0f, paint);
            }
            if (this.a) {
                return;
            }
        }
        an.h3(new f00(this, (byte) 14));
    }
}
