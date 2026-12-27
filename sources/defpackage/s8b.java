package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.messenger.Utilities;
public final class s8b implements Runnable {
    public final byte a;
    public final t8b b;
    public final int c;

    public s8b(t8b t8bVar, int i, byte b) {
        this.a = b;
        this.b = t8bVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        t8b t8bVar = this.b;
        switch (b) {
            case 0:
                int i2 = t8bVar.k;
                x5b[] x5bVarArr = t8bVar.c;
                if (x5bVarArr[i] == null) {
                    x5bVarArr[i] = new x5b(i2);
                }
                Bitmap bitmap = t8bVar.e;
                if (bitmap == null) {
                    t8bVar.e = Bitmap.createBitmap(i2, i2, Bitmap.Config.ALPHA_8);
                    t8bVar.f = new Canvas(t8bVar.e);
                } else {
                    bitmap.eraseColor(0);
                }
                t8bVar.a(t8bVar.f);
                Utilities.copyBitmaps(t8bVar.e, (Bitmap) x5bVarArr[i].b);
                an.h3(new s8b(t8bVar, i, (byte) 1));
                return;
            default:
                t8bVar.d = i;
                t8bVar.g.setShader((BitmapShader) t8bVar.c[i].c);
                t8bVar.j = false;
                return;
        }
    }
}
