package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.messenger.Utilities;
public final class mua implements Runnable {
    public final byte a;
    public final nua b;
    public final int c;

    public mua(nua nuaVar, int i, byte b) {
        this.a = b;
        this.b = nuaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        nua nuaVar = this.b;
        switch (b) {
            case 0:
                int i2 = nuaVar.k;
                jl4[] jl4VarArr = nuaVar.c;
                if (jl4VarArr[i] == null) {
                    jl4VarArr[i] = new jl4(i2);
                }
                Bitmap bitmap = nuaVar.e;
                if (bitmap == null) {
                    nuaVar.e = Bitmap.createBitmap(i2, i2, Bitmap.Config.ALPHA_8);
                    nuaVar.f = new Canvas(nuaVar.e);
                } else {
                    bitmap.eraseColor(0);
                }
                nuaVar.a(nuaVar.f, nuaVar.o);
                Utilities.copyBitmaps(nuaVar.e, (Bitmap) jl4VarArr[i].b);
                gl.d3(new mua(nuaVar, i, (byte) 1));
                return;
            default:
                nuaVar.d = i;
                nuaVar.g.setShader((BitmapShader) nuaVar.c[i].c);
                nuaVar.j = false;
                nuaVar.p = true;
                return;
        }
    }
}
