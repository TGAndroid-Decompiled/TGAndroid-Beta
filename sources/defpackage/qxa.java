package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.messenger.Utilities;
public final class qxa implements Runnable {
    public final byte a;
    public final rxa b;
    public final int c;

    public qxa(rxa rxaVar, int i, byte b) {
        this.a = b;
        this.b = rxaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        rxa rxaVar = this.b;
        switch (b) {
            case 0:
                int i2 = rxaVar.k;
                cj9[] cj9VarArr = rxaVar.c;
                if (cj9VarArr[i] == null) {
                    cj9VarArr[i] = new cj9(i2);
                }
                Bitmap bitmap = rxaVar.e;
                if (bitmap == null) {
                    rxaVar.e = Bitmap.createBitmap(i2, i2, Bitmap.Config.ALPHA_8);
                    rxaVar.f = new Canvas(rxaVar.e);
                } else {
                    bitmap.eraseColor(0);
                }
                rxaVar.a(rxaVar.f);
                Utilities.copyBitmaps(rxaVar.e, (Bitmap) cj9VarArr[i].b);
                nm.h3(new qxa(rxaVar, i, (byte) 1));
                return;
            default:
                rxaVar.d = i;
                rxaVar.g.setShader((BitmapShader) rxaVar.c[i].c);
                rxaVar.j = false;
                return;
        }
    }
}
