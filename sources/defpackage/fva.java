package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.messenger.Utilities;
public final class fva implements Runnable {
    public final byte a;
    public final gva b;
    public final int c;

    public fva(gva gvaVar, int i, byte b) {
        this.a = b;
        this.b = gvaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        gva gvaVar = this.b;
        switch (b) {
            case 0:
                int i2 = gvaVar.k;
                dm4[] dm4VarArr = gvaVar.c;
                if (dm4VarArr[i] == null) {
                    dm4VarArr[i] = new dm4(i2);
                }
                Bitmap bitmap = gvaVar.e;
                if (bitmap == null) {
                    gvaVar.e = Bitmap.createBitmap(i2, i2, Bitmap.Config.ALPHA_8);
                    gvaVar.f = new Canvas(gvaVar.e);
                } else {
                    bitmap.eraseColor(0);
                }
                gvaVar.a(gvaVar.f, gvaVar.o);
                Utilities.copyBitmaps(gvaVar.e, (Bitmap) dm4VarArr[i].b);
                ol.d3(new fva(gvaVar, i, (byte) 1));
                return;
            default:
                gvaVar.d = i;
                gvaVar.g.setShader((BitmapShader) gvaVar.c[i].c);
                gvaVar.j = false;
                gvaVar.p = true;
                return;
        }
    }
}
