package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;
public final class em0 implements Runnable {
    public boolean a;
    public int b;
    public int c;
    public final fm0 d;

    public em0(fm0 fm0Var) {
        this.d = fm0Var;
    }

    @Override
    public final void run() {
        int i;
        Bitmap bitmap;
        fm0 fm0Var = this.d;
        Paint paint = fm0Var.w;
        if (fm0Var.f == null) {
            fm0Var.f = new Bitmap[2];
            fm0Var.i = new Canvas[2];
        }
        int i2 = (int) (this.b / 15.0f);
        for (int i3 = 0; i3 < 2; i3++) {
            if (i3 == 0) {
                i = fm0Var.s;
            } else {
                i = this.c;
            }
            int i4 = (int) (i / 15.0f);
            Bitmap bitmap2 = fm0Var.f[i3];
            if (bitmap2 != null && ((bitmap2.getHeight() != i4 || fm0Var.f[i3].getWidth() != i2) && (bitmap = fm0Var.f[i3]) != null)) {
                bitmap.recycle();
                fm0Var.f[i3] = null;
            }
            System.currentTimeMillis();
            Bitmap[] bitmapArr = fm0Var.f;
            if (bitmapArr[i3] == null) {
                try {
                    bitmapArr[i3] = Bitmap.createBitmap(i2, i4, Bitmap.Config.ARGB_8888);
                    fm0Var.i[i3] = new Canvas(fm0Var.f[i3]);
                    fm0Var.i[i3].scale(i2 / fm0Var.e[i3].getWidth(), i4 / fm0Var.e[i3].getHeight());
                } catch (Throwable th) {
                    mf4.g(th, true);
                }
            }
            Bitmap[] bitmapArr2 = fm0Var.f;
            if (i3 == 1) {
                bitmapArr2[i3].eraseColor(nwb.w0(nwb.d6, fm0Var.y));
            } else {
                bitmapArr2[i3].eraseColor(0);
            }
            paint.setAlpha(255);
            Utilities.stackBlurBitmap(fm0Var.e[i3], 15);
            Canvas canvas = fm0Var.i[i3];
            if (canvas != null) {
                canvas.drawBitmap(fm0Var.e[i3], 0.0f, 0.0f, paint);
            }
            if (this.a) {
                return;
            }
        }
        bm.f3(new bz(this, (byte) 14));
    }
}
