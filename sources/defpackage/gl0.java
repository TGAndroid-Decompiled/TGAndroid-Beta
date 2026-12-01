package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;
public final class gl0 implements Runnable {
    public boolean a;
    public int b;
    public int c;
    public final hl0 d;

    public gl0(hl0 hl0Var) {
        this.d = hl0Var;
    }

    @Override
    public final void run() {
        int i;
        Bitmap bitmap;
        hl0 hl0Var = this.d;
        Paint paint = hl0Var.w;
        if (hl0Var.f == null) {
            hl0Var.f = new Bitmap[2];
            hl0Var.i = new Canvas[2];
        }
        int i2 = (int) (this.b / 15.0f);
        for (int i3 = 0; i3 < 2; i3++) {
            if (i3 == 0) {
                i = hl0Var.s;
            } else {
                i = this.c;
            }
            int i4 = (int) (i / 15.0f);
            Bitmap bitmap2 = hl0Var.f[i3];
            if (bitmap2 != null && ((bitmap2.getHeight() != i4 || hl0Var.f[i3].getWidth() != i2) && (bitmap = hl0Var.f[i3]) != null)) {
                bitmap.recycle();
                hl0Var.f[i3] = null;
            }
            System.currentTimeMillis();
            Bitmap[] bitmapArr = hl0Var.f;
            if (bitmapArr[i3] == null) {
                try {
                    bitmapArr[i3] = Bitmap.createBitmap(i2, i4, Bitmap.Config.ARGB_8888);
                    hl0Var.i[i3] = new Canvas(hl0Var.f[i3]);
                    hl0Var.i[i3].scale(i2 / hl0Var.e[i3].getWidth(), i4 / hl0Var.e[i3].getHeight());
                } catch (Throwable th) {
                    zd4.g(th, true);
                }
            }
            Bitmap[] bitmapArr2 = hl0Var.f;
            if (i3 == 1) {
                bitmapArr2[i3].eraseColor(etb.v0(etb.d6, hl0Var.y));
            } else {
                bitmapArr2[i3].eraseColor(0);
            }
            paint.setAlpha(255);
            Utilities.stackBlurBitmap(hl0Var.e[i3], 15);
            Canvas canvas = hl0Var.i[i3];
            if (canvas != null) {
                canvas.drawBitmap(hl0Var.e[i3], 0.0f, 0.0f, paint);
            }
            if (this.a) {
                return;
            }
        }
        gl.d3(new rz(this, (byte) 12));
    }
}
