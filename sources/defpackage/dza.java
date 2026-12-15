package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.messenger.Utilities;
public final class dza implements Runnable {
    public final byte a;
    public final fza b;
    public final int c;

    public dza(fza fzaVar, int i, byte b) {
        this.a = b;
        this.b = fzaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        fza fzaVar = this.b;
        switch (b) {
            case 0:
                int i2 = fzaVar.k;
                eza[] ezaVarArr = fzaVar.c;
                if (ezaVarArr[i] == null) {
                    ezaVarArr[i] = new eza(i2);
                }
                Bitmap bitmap = fzaVar.e;
                if (bitmap == null) {
                    fzaVar.e = Bitmap.createBitmap(i2, i2, Bitmap.Config.ALPHA_8);
                    fzaVar.f = new Canvas(fzaVar.e);
                } else {
                    bitmap.eraseColor(0);
                }
                fzaVar.a(fzaVar.f);
                Utilities.copyBitmaps(fzaVar.e, (Bitmap) ezaVarArr[i].b);
                bm.f3(new dza(fzaVar, i, (byte) 1));
                return;
            default:
                fzaVar.d = i;
                fzaVar.g.setShader((BitmapShader) fzaVar.c[i].c);
                fzaVar.j = false;
                return;
        }
    }
}
