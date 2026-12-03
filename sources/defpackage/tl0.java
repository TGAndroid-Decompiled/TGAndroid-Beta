package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;
public final class tl0 implements Runnable {
    public boolean a;
    public int b;
    public int c;
    public final ul0 d;

    public tl0(ul0 ul0Var) {
        this.d = ul0Var;
    }

    @Override
    public final void run() {
        int i;
        Bitmap bitmap;
        ul0 ul0Var = this.d;
        Paint paint = ul0Var.w;
        if (ul0Var.f == null) {
            ul0Var.f = new Bitmap[2];
            ul0Var.i = new Canvas[2];
        }
        int i2 = (int) (this.b / 15.0f);
        for (int i3 = 0; i3 < 2; i3++) {
            if (i3 == 0) {
                i = ul0Var.s;
            } else {
                i = this.c;
            }
            int i4 = (int) (i / 15.0f);
            Bitmap bitmap2 = ul0Var.f[i3];
            if (bitmap2 != null && ((bitmap2.getHeight() != i4 || ul0Var.f[i3].getWidth() != i2) && (bitmap = ul0Var.f[i3]) != null)) {
                bitmap.recycle();
                ul0Var.f[i3] = null;
            }
            System.currentTimeMillis();
            Bitmap[] bitmapArr = ul0Var.f;
            if (bitmapArr[i3] == null) {
                try {
                    bitmapArr[i3] = Bitmap.createBitmap(i2, i4, Bitmap.Config.ARGB_8888);
                    ul0Var.i[i3] = new Canvas(ul0Var.f[i3]);
                    ul0Var.i[i3].scale(i2 / ul0Var.e[i3].getWidth(), i4 / ul0Var.e[i3].getHeight());
                } catch (Throwable th) {
                    ve4.g(th, true);
                }
            }
            Bitmap[] bitmapArr2 = ul0Var.f;
            if (i3 == 1) {
                bitmapArr2[i3].eraseColor(wtb.v0(wtb.d6, ul0Var.y));
            } else {
                bitmapArr2[i3].eraseColor(0);
            }
            paint.setAlpha(255);
            Utilities.stackBlurBitmap(ul0Var.e[i3], 15);
            Canvas canvas = ul0Var.i[i3];
            if (canvas != null) {
                canvas.drawBitmap(ul0Var.e[i3], 0.0f, 0.0f, paint);
            }
            if (this.a) {
                return;
            }
        }
        pl.e3(new f00(this, (byte) 12));
    }
}
