package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;
public final class fm0 implements Runnable {
    public boolean a;
    public int b;
    public int c;
    public final gm0 d;

    public fm0(gm0 gm0Var) {
        this.d = gm0Var;
    }

    @Override
    public final void run() {
        int i;
        Bitmap bitmap;
        gm0 gm0Var = this.d;
        Paint paint = gm0Var.w;
        if (gm0Var.f == null) {
            gm0Var.f = new Bitmap[2];
            gm0Var.i = new Canvas[2];
        }
        int i2 = (int) (this.b / 15.0f);
        for (int i3 = 0; i3 < 2; i3++) {
            if (i3 == 0) {
                i = gm0Var.s;
            } else {
                i = this.c;
            }
            int i4 = (int) (i / 15.0f);
            Bitmap bitmap2 = gm0Var.f[i3];
            if (bitmap2 != null && ((bitmap2.getHeight() != i4 || gm0Var.f[i3].getWidth() != i2) && (bitmap = gm0Var.f[i3]) != null)) {
                bitmap.recycle();
                gm0Var.f[i3] = null;
            }
            System.currentTimeMillis();
            Bitmap[] bitmapArr = gm0Var.f;
            if (bitmapArr[i3] == null) {
                try {
                    bitmapArr[i3] = Bitmap.createBitmap(i2, i4, Bitmap.Config.ARGB_8888);
                    gm0Var.i[i3] = new Canvas(gm0Var.f[i3]);
                    gm0Var.i[i3].scale(i2 / gm0Var.e[i3].getWidth(), i4 / gm0Var.e[i3].getHeight());
                } catch (Throwable th) {
                    bg4.g(th, true);
                }
            }
            Bitmap[] bitmapArr2 = gm0Var.f;
            if (i3 == 1) {
                bitmapArr2[i3].eraseColor(cyb.u0(cyb.X5, gm0Var.y));
            } else {
                bitmapArr2[i3].eraseColor(0);
            }
            paint.setAlpha(255);
            Utilities.stackBlurBitmap(gm0Var.e[i3], 15);
            Canvas canvas = gm0Var.i[i3];
            if (canvas != null) {
                canvas.drawBitmap(gm0Var.e[i3], 0.0f, 0.0f, paint);
            }
            if (this.a) {
                return;
            }
        }
        bm.f3(new uz(this, (byte) 13));
    }
}
