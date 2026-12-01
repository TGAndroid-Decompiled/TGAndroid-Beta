package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.messenger.Utilities;
public final class jua implements Runnable {
    public final byte a;
    public final kua b;
    public final int c;

    public jua(kua kuaVar, int i, byte b) {
        this.a = b;
        this.b = kuaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        kua kuaVar = this.b;
        switch (b) {
            case 0:
                int i2 = kuaVar.k;
                jl4[] jl4VarArr = kuaVar.c;
                if (jl4VarArr[i] == null) {
                    jl4VarArr[i] = new jl4(i2);
                }
                Bitmap bitmap = kuaVar.e;
                if (bitmap == null) {
                    kuaVar.e = Bitmap.createBitmap(i2, i2, Bitmap.Config.ALPHA_8);
                    kuaVar.f = new Canvas(kuaVar.e);
                } else {
                    bitmap.eraseColor(0);
                }
                kuaVar.a(kuaVar.f, kuaVar.o);
                Utilities.copyBitmaps(kuaVar.e, (Bitmap) jl4VarArr[i].b);
                gl.d3(new jua(kuaVar, i, (byte) 1));
                return;
            default:
                kuaVar.d = i;
                kuaVar.g.setShader((BitmapShader) kuaVar.c[i].c);
                kuaVar.j = false;
                kuaVar.p = true;
                return;
        }
    }
}
