package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.messenger.Utilities;
public final class c7b implements Runnable {
    public final byte a;
    public final d7b b;
    public final int c;

    public c7b(d7b d7bVar, int i, byte b) {
        this.a = b;
        this.b = d7bVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        d7b d7bVar = this.b;
        switch (b) {
            case 0:
                int i2 = d7bVar.k;
                hsa[] hsaVarArr = d7bVar.c;
                if (hsaVarArr[i] == null) {
                    hsaVarArr[i] = new hsa(i2);
                }
                Bitmap bitmap = d7bVar.e;
                if (bitmap == null) {
                    d7bVar.e = Bitmap.createBitmap(i2, i2, Bitmap.Config.ALPHA_8);
                    d7bVar.f = new Canvas(d7bVar.e);
                } else {
                    bitmap.eraseColor(0);
                }
                d7bVar.a(d7bVar.f);
                Utilities.copyBitmaps(d7bVar.e, (Bitmap) hsaVarArr[i].b);
                cm.f3(new c7b(d7bVar, i, (byte) 1));
                return;
            default:
                d7bVar.d = i;
                d7bVar.g.setShader((BitmapShader) d7bVar.c[i].c);
                d7bVar.j = false;
                return;
        }
    }
}
