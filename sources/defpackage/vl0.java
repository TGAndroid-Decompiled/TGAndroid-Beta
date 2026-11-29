package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;
public final class vl0 implements Runnable {
    public boolean a;
    public int b;
    public int c;
    public final wl0 d;

    public vl0(wl0 wl0Var) {
        this.d = wl0Var;
    }

    @Override
    public final void run() {
        int i;
        Bitmap bitmap;
        wl0 wl0Var = this.d;
        Paint paint = wl0Var.w;
        if (wl0Var.f == null) {
            wl0Var.f = new Bitmap[2];
            wl0Var.i = new Canvas[2];
        }
        int i2 = (int) (this.b / 15.0f);
        for (int i3 = 0; i3 < 2; i3++) {
            if (i3 == 0) {
                i = wl0Var.s;
            } else {
                i = this.c;
            }
            int i4 = (int) (i / 15.0f);
            Bitmap bitmap2 = wl0Var.f[i3];
            if (bitmap2 != null && ((bitmap2.getHeight() != i4 || wl0Var.f[i3].getWidth() != i2) && (bitmap = wl0Var.f[i3]) != null)) {
                bitmap.recycle();
                wl0Var.f[i3] = null;
            }
            System.currentTimeMillis();
            Bitmap[] bitmapArr = wl0Var.f;
            if (bitmapArr[i3] == null) {
                try {
                    bitmapArr[i3] = Bitmap.createBitmap(i2, i4, Bitmap.Config.ARGB_8888);
                    wl0Var.i[i3] = new Canvas(wl0Var.f[i3]);
                    wl0Var.i[i3].scale(i2 / wl0Var.e[i3].getWidth(), i4 / wl0Var.e[i3].getHeight());
                } catch (Throwable th) {
                    fd4.g(th, true);
                }
            }
            Bitmap[] bitmapArr2 = wl0Var.f;
            if (i3 == 1) {
                bitmapArr2[i3].eraseColor(brb.v0(brb.d6, wl0Var.y));
            } else {
                bitmapArr2[i3].eraseColor(0);
            }
            paint.setAlpha(255);
            Utilities.stackBlurBitmap(wl0Var.e[i3], 15);
            Canvas canvas = wl0Var.i[i3];
            if (canvas != null) {
                canvas.drawBitmap(wl0Var.e[i3], 0.0f, 0.0f, paint);
            }
            if (this.a) {
                return;
            }
        }
        hm.c3(new f00(this, (byte) 12));
    }
}
