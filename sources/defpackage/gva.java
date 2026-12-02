package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.messenger.Utilities;
public final class gva implements Runnable {
    public final byte a;
    public final hva b;
    public final int c;

    public gva(hva hvaVar, int i, byte b) {
        this.a = b;
        this.b = hvaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        hva hvaVar = this.b;
        switch (b) {
            case 0:
                int i2 = hvaVar.k;
                em4[] em4VarArr = hvaVar.c;
                if (em4VarArr[i] == null) {
                    em4VarArr[i] = new em4(i2);
                }
                Bitmap bitmap = hvaVar.e;
                if (bitmap == null) {
                    hvaVar.e = Bitmap.createBitmap(i2, i2, Bitmap.Config.ALPHA_8);
                    hvaVar.f = new Canvas(hvaVar.e);
                } else {
                    bitmap.eraseColor(0);
                }
                hvaVar.a(hvaVar.f, hvaVar.o);
                Utilities.copyBitmaps(hvaVar.e, (Bitmap) em4VarArr[i].b);
                ol.d3(new gva(hvaVar, i, (byte) 1));
                return;
            default:
                hvaVar.d = i;
                hvaVar.g.setShader((BitmapShader) hvaVar.c[i].c);
                hvaVar.j = false;
                hvaVar.p = true;
                return;
        }
    }
}
