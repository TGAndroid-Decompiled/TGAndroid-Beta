package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.messenger.Utilities;
public final class gza implements Runnable {
    public final byte a;
    public final iza b;
    public final int c;

    public gza(iza izaVar, int i, byte b) {
        this.a = b;
        this.b = izaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        iza izaVar = this.b;
        switch (b) {
            case 0:
                int i2 = izaVar.k;
                hza[] hzaVarArr = izaVar.c;
                if (hzaVarArr[i] == null) {
                    hzaVarArr[i] = new hza(i2);
                }
                Bitmap bitmap = izaVar.e;
                if (bitmap == null) {
                    izaVar.e = Bitmap.createBitmap(i2, i2, Bitmap.Config.ALPHA_8);
                    izaVar.f = new Canvas(izaVar.e);
                } else {
                    bitmap.eraseColor(0);
                }
                izaVar.a(izaVar.f);
                Utilities.copyBitmaps(izaVar.e, (Bitmap) hzaVarArr[i].b);
                bm.f3(new gza(izaVar, i, (byte) 1));
                return;
            default:
                izaVar.d = i;
                izaVar.g.setShader((BitmapShader) izaVar.c[i].c);
                izaVar.j = false;
                return;
        }
    }
}
