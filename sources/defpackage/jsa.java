package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.messenger.Utilities;
public final class jsa implements Runnable {
    public final byte a;
    public final ksa b;
    public final int c;

    public jsa(ksa ksaVar, int i, byte b) {
        this.a = b;
        this.b = ksaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ksa ksaVar = this.b;
        switch (b) {
            case 0:
                int i2 = ksaVar.k;
                pk4[] pk4VarArr = ksaVar.c;
                if (pk4VarArr[i] == null) {
                    pk4VarArr[i] = new pk4(i2);
                }
                Bitmap bitmap = ksaVar.e;
                if (bitmap == null) {
                    ksaVar.e = Bitmap.createBitmap(i2, i2, Bitmap.Config.ALPHA_8);
                    ksaVar.f = new Canvas(ksaVar.e);
                } else {
                    bitmap.eraseColor(0);
                }
                ksaVar.a(ksaVar.f, ksaVar.o);
                Utilities.copyBitmaps(ksaVar.e, (Bitmap) pk4VarArr[i].b);
                hm.c3(new jsa(ksaVar, i, (byte) 1));
                return;
            default:
                ksaVar.d = i;
                ksaVar.g.setShader((BitmapShader) ksaVar.c[i].c);
                ksaVar.j = false;
                ksaVar.p = true;
                return;
        }
    }
}
