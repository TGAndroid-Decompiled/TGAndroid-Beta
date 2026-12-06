package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.messenger.Utilities;
public final class bxa implements Runnable {
    public final byte a;
    public final dxa b;
    public final int c;

    public bxa(dxa dxaVar, int i, byte b) {
        this.a = b;
        this.b = dxaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        dxa dxaVar = this.b;
        switch (b) {
            case 0:
                int i2 = dxaVar.k;
                cxa[] cxaVarArr = dxaVar.c;
                if (cxaVarArr[i] == null) {
                    cxaVarArr[i] = new cxa(i2);
                }
                Bitmap bitmap = dxaVar.e;
                if (bitmap == null) {
                    dxaVar.e = Bitmap.createBitmap(i2, i2, Bitmap.Config.ALPHA_8);
                    dxaVar.f = new Canvas(dxaVar.e);
                } else {
                    bitmap.eraseColor(0);
                }
                dxaVar.a(dxaVar.f);
                Utilities.copyBitmaps(dxaVar.e, (Bitmap) cxaVarArr[i].b);
                ul.e3(new bxa(dxaVar, i, (byte) 1));
                return;
            default:
                dxaVar.d = i;
                dxaVar.g.setShader((BitmapShader) dxaVar.c[i].c);
                dxaVar.j = false;
                return;
        }
    }
}
