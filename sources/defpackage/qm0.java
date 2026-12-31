package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;
public final class qm0 implements Runnable {
    public boolean a;
    public int b;
    public int c;
    public final rm0 d;

    public qm0(rm0 rm0Var) {
        this.d = rm0Var;
    }

    @Override
    public final void run() {
        int i;
        Bitmap bitmap;
        rm0 rm0Var = this.d;
        Paint paint = rm0Var.w;
        if (rm0Var.f == null) {
            rm0Var.f = new Bitmap[2];
            rm0Var.i = new Canvas[2];
        }
        int i2 = (int) (this.b / 15.0f);
        for (int i3 = 0; i3 < 2; i3++) {
            if (i3 == 0) {
                i = rm0Var.s;
            } else {
                i = this.c;
            }
            int i4 = (int) (i / 15.0f);
            Bitmap bitmap2 = rm0Var.f[i3];
            if (bitmap2 != null && ((bitmap2.getHeight() != i4 || rm0Var.f[i3].getWidth() != i2) && (bitmap = rm0Var.f[i3]) != null)) {
                bitmap.recycle();
                rm0Var.f[i3] = null;
            }
            System.currentTimeMillis();
            Bitmap[] bitmapArr = rm0Var.f;
            if (bitmapArr[i3] == null) {
                try {
                    bitmapArr[i3] = Bitmap.createBitmap(i2, i4, Bitmap.Config.ARGB_8888);
                    rm0Var.i[i3] = new Canvas(rm0Var.f[i3]);
                    rm0Var.i[i3].scale(i2 / rm0Var.e[i3].getWidth(), i4 / rm0Var.e[i3].getHeight());
                } catch (Throwable th) {
                    qe4.g(th, true);
                }
            }
            Bitmap[] bitmapArr2 = rm0Var.f;
            if (i3 == 1) {
                bitmapArr2[i3].eraseColor(ave.u0(ave.X5, rm0Var.y));
            } else {
                bitmapArr2[i3].eraseColor(0);
            }
            paint.setAlpha(255);
            Utilities.stackBlurBitmap(rm0Var.e[i3], 15);
            Canvas canvas = rm0Var.i[i3];
            if (canvas != null) {
                canvas.drawBitmap(rm0Var.e[i3], 0.0f, 0.0f, paint);
            }
            if (this.a) {
                return;
            }
        }
        pm.h3(new mz(this, (byte) 14));
    }
}
