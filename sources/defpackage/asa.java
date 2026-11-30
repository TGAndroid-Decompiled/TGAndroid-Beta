package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.messenger.Utilities;
public final class asa implements Runnable {
    public final byte a;
    public final bsa b;
    public final int c;

    public asa(bsa bsaVar, int i, byte b) {
        this.a = b;
        this.b = bsaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        bsa bsaVar = this.b;
        switch (b) {
            case 0:
                int i2 = bsaVar.k;
                vn4[] vn4VarArr = bsaVar.c;
                if (vn4VarArr[i] == null) {
                    vn4VarArr[i] = new vn4(i2);
                }
                Bitmap bitmap = bsaVar.e;
                if (bitmap == null) {
                    bsaVar.e = Bitmap.createBitmap(i2, i2, Bitmap.Config.ALPHA_8);
                    bsaVar.f = new Canvas(bsaVar.e);
                } else {
                    bitmap.eraseColor(0);
                }
                bsaVar.a(bsaVar.f, bsaVar.o);
                Utilities.copyBitmaps(bsaVar.e, (Bitmap) vn4VarArr[i].b);
                gl.d3(new asa(bsaVar, i, (byte) 1));
                return;
            default:
                bsaVar.d = i;
                bsaVar.g.setShader((BitmapShader) bsaVar.c[i].c);
                bsaVar.j = false;
                bsaVar.p = true;
                return;
        }
    }
}
