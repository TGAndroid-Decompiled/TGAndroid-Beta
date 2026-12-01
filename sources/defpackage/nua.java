package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.messenger.Utilities;
public final class nua implements Runnable {
    public final byte a;
    public final oua b;
    public final int c;

    public nua(oua ouaVar, int i, byte b) {
        this.a = b;
        this.b = ouaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        oua ouaVar = this.b;
        switch (b) {
            case 0:
                int i2 = ouaVar.k;
                jl4[] jl4VarArr = ouaVar.c;
                if (jl4VarArr[i] == null) {
                    jl4VarArr[i] = new jl4(i2);
                }
                Bitmap bitmap = ouaVar.e;
                if (bitmap == null) {
                    ouaVar.e = Bitmap.createBitmap(i2, i2, Bitmap.Config.ALPHA_8);
                    ouaVar.f = new Canvas(ouaVar.e);
                } else {
                    bitmap.eraseColor(0);
                }
                ouaVar.a(ouaVar.f, ouaVar.o);
                Utilities.copyBitmaps(ouaVar.e, (Bitmap) jl4VarArr[i].b);
                gl.d3(new nua(ouaVar, i, (byte) 1));
                return;
            default:
                ouaVar.d = i;
                ouaVar.g.setShader((BitmapShader) ouaVar.c[i].c);
                ouaVar.j = false;
                ouaVar.p = true;
                return;
        }
    }
}
