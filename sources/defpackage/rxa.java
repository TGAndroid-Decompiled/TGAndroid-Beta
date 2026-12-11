package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.messenger.Utilities;
public final class rxa implements Runnable {
    public final byte a;
    public final txa b;
    public final int c;

    public rxa(txa txaVar, int i, byte b) {
        this.a = b;
        this.b = txaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        txa txaVar = this.b;
        switch (b) {
            case 0:
                int i2 = txaVar.k;
                sxa[] sxaVarArr = txaVar.c;
                if (sxaVarArr[i] == null) {
                    sxaVarArr[i] = new sxa(i2);
                }
                Bitmap bitmap = txaVar.e;
                if (bitmap == null) {
                    txaVar.e = Bitmap.createBitmap(i2, i2, Bitmap.Config.ALPHA_8);
                    txaVar.f = new Canvas(txaVar.e);
                } else {
                    bitmap.eraseColor(0);
                }
                txaVar.a(txaVar.f);
                Utilities.copyBitmaps(txaVar.e, (Bitmap) sxaVarArr[i].b);
                am.f3(new rxa(txaVar, i, (byte) 1));
                return;
            default:
                txaVar.d = i;
                txaVar.g.setShader((BitmapShader) txaVar.c[i].c);
                txaVar.j = false;
                return;
        }
    }
}
