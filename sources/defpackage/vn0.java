package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;
public final class vn0 implements Runnable {
    public boolean a;
    public int b;
    public int c;
    public final wn0 d;

    public vn0(wn0 wn0Var) {
        this.d = wn0Var;
    }

    @Override
    public final void run() {
        int i;
        Bitmap bitmap;
        wn0 wn0Var = this.d;
        Paint paint = wn0Var.w;
        if (wn0Var.f == null) {
            wn0Var.f = new Bitmap[2];
            wn0Var.i = new Canvas[2];
        }
        int i2 = (int) (this.b / 15.0f);
        for (int i3 = 0; i3 < 2; i3++) {
            if (i3 == 0) {
                i = wn0Var.s;
            } else {
                i = this.c;
            }
            int i4 = (int) (i / 15.0f);
            Bitmap bitmap2 = wn0Var.f[i3];
            if (bitmap2 != null && ((bitmap2.getHeight() != i4 || wn0Var.f[i3].getWidth() != i2) && (bitmap = wn0Var.f[i3]) != null)) {
                bitmap.recycle();
                wn0Var.f[i3] = null;
            }
            System.currentTimeMillis();
            Bitmap[] bitmapArr = wn0Var.f;
            if (bitmapArr[i3] == null) {
                try {
                    bitmapArr[i3] = Bitmap.createBitmap(i2, i4, Bitmap.Config.ARGB_8888);
                    wn0Var.i[i3] = new Canvas(wn0Var.f[i3]);
                    wn0Var.i[i3].scale(i2 / wn0Var.e[i3].getWidth(), i4 / wn0Var.e[i3].getHeight());
                } catch (Throwable th) {
                    rk4.g(th, true);
                }
            }
            Bitmap[] bitmapArr2 = wn0Var.f;
            if (i3 == 1) {
                bitmapArr2[i3].eraseColor(d7c.u0(d7c.X5, wn0Var.y));
            } else {
                bitmapArr2[i3].eraseColor(0);
            }
            paint.setAlpha(255);
            Utilities.stackBlurBitmap(wn0Var.e[i3], 15);
            Canvas canvas = wn0Var.i[i3];
            if (canvas != null) {
                canvas.drawBitmap(wn0Var.e[i3], 0.0f, 0.0f, paint);
            }
            if (this.a) {
                return;
            }
        }
        cn.g3(new h00(this, (byte) 14));
    }
}
