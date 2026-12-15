package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.messenger.Utilities;
public final class eza implements Runnable {
    public final byte a;
    public final gza b;
    public final int c;

    public eza(gza gzaVar, int i, byte b) {
        this.a = b;
        this.b = gzaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        gza gzaVar = this.b;
        switch (b) {
            case 0:
                int i2 = gzaVar.k;
                fza[] fzaVarArr = gzaVar.c;
                if (fzaVarArr[i] == null) {
                    fzaVarArr[i] = new fza(i2);
                }
                Bitmap bitmap = gzaVar.e;
                if (bitmap == null) {
                    gzaVar.e = Bitmap.createBitmap(i2, i2, Bitmap.Config.ALPHA_8);
                    gzaVar.f = new Canvas(gzaVar.e);
                } else {
                    bitmap.eraseColor(0);
                }
                gzaVar.a(gzaVar.f);
                Utilities.copyBitmaps(gzaVar.e, (Bitmap) fzaVarArr[i].b);
                bm.f3(new eza(gzaVar, i, (byte) 1));
                return;
            default:
                gzaVar.d = i;
                gzaVar.g.setShader((BitmapShader) gzaVar.c[i].c);
                gzaVar.j = false;
                return;
        }
    }
}
