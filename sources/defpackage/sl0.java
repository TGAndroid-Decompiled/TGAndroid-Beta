package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;
public final class sl0 implements Runnable {
    public boolean a;
    public int b;
    public int c;
    public final tl0 d;

    public sl0(tl0 tl0Var) {
        this.d = tl0Var;
    }

    @Override
    public final void run() {
        int i;
        Bitmap bitmap;
        tl0 tl0Var = this.d;
        Paint paint = tl0Var.w;
        if (tl0Var.f == null) {
            tl0Var.f = new Bitmap[2];
            tl0Var.i = new Canvas[2];
        }
        int i2 = (int) (this.b / 15.0f);
        for (int i3 = 0; i3 < 2; i3++) {
            if (i3 == 0) {
                i = tl0Var.s;
            } else {
                i = this.c;
            }
            int i4 = (int) (i / 15.0f);
            Bitmap bitmap2 = tl0Var.f[i3];
            if (bitmap2 != null && ((bitmap2.getHeight() != i4 || tl0Var.f[i3].getWidth() != i2) && (bitmap = tl0Var.f[i3]) != null)) {
                bitmap.recycle();
                tl0Var.f[i3] = null;
            }
            System.currentTimeMillis();
            Bitmap[] bitmapArr = tl0Var.f;
            if (bitmapArr[i3] == null) {
                try {
                    bitmapArr[i3] = Bitmap.createBitmap(i2, i4, Bitmap.Config.ARGB_8888);
                    tl0Var.i[i3] = new Canvas(tl0Var.f[i3]);
                    tl0Var.i[i3].scale(i2 / tl0Var.e[i3].getWidth(), i4 / tl0Var.e[i3].getHeight());
                } catch (Throwable th) {
                    ve4.g(th, true);
                }
            }
            Bitmap[] bitmapArr2 = tl0Var.f;
            if (i3 == 1) {
                bitmapArr2[i3].eraseColor(xtb.v0(xtb.d6, tl0Var.y));
            } else {
                bitmapArr2[i3].eraseColor(0);
            }
            paint.setAlpha(255);
            Utilities.stackBlurBitmap(tl0Var.e[i3], 15);
            Canvas canvas = tl0Var.i[i3];
            if (canvas != null) {
                canvas.drawBitmap(tl0Var.e[i3], 0.0f, 0.0f, paint);
            }
            if (this.a) {
                return;
            }
        }
        ol.d3(new e00(this, (byte) 12));
    }
}
