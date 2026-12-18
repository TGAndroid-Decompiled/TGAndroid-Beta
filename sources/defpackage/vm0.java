package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;
public final class vm0 implements Runnable {
    public boolean a;
    public int b;
    public int c;
    public final wm0 d;

    public vm0(wm0 wm0Var) {
        this.d = wm0Var;
    }

    @Override
    public final void run() {
        int i;
        Bitmap bitmap;
        wm0 wm0Var = this.d;
        Paint paint = wm0Var.w;
        if (wm0Var.f == null) {
            wm0Var.f = new Bitmap[2];
            wm0Var.i = new Canvas[2];
        }
        int i2 = (int) (this.b / 15.0f);
        for (int i3 = 0; i3 < 2; i3++) {
            if (i3 == 0) {
                i = wm0Var.s;
            } else {
                i = this.c;
            }
            int i4 = (int) (i / 15.0f);
            Bitmap bitmap2 = wm0Var.f[i3];
            if (bitmap2 != null && ((bitmap2.getHeight() != i4 || wm0Var.f[i3].getWidth() != i2) && (bitmap = wm0Var.f[i3]) != null)) {
                bitmap.recycle();
                wm0Var.f[i3] = null;
            }
            System.currentTimeMillis();
            Bitmap[] bitmapArr = wm0Var.f;
            if (bitmapArr[i3] == null) {
                try {
                    bitmapArr[i3] = Bitmap.createBitmap(i2, i4, Bitmap.Config.ARGB_8888);
                    wm0Var.i[i3] = new Canvas(wm0Var.f[i3]);
                    wm0Var.i[i3].scale(i2 / wm0Var.e[i3].getWidth(), i4 / wm0Var.e[i3].getHeight());
                } catch (Throwable th) {
                    pj4.g(th, true);
                }
            }
            Bitmap[] bitmapArr2 = wm0Var.f;
            if (i3 == 1) {
                bitmapArr2[i3].eraseColor(j6c.u0(j6c.X5, wm0Var.y));
            } else {
                bitmapArr2[i3].eraseColor(0);
            }
            paint.setAlpha(255);
            Utilities.stackBlurBitmap(wm0Var.e[i3], 15);
            Canvas canvas = wm0Var.i[i3];
            if (canvas != null) {
                canvas.drawBitmap(wm0Var.e[i3], 0.0f, 0.0f, paint);
            }
            if (this.a) {
                return;
            }
        }
        cm.f3(new a00(this, (byte) 12));
    }
}
