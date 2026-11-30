package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.messenger.Utilities;
public final class ita implements Runnable {
    public final byte a;
    public final jta b;
    public final int c;

    public ita(jta jtaVar, int i, byte b) {
        this.a = b;
        this.b = jtaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        jta jtaVar = this.b;
        switch (b) {
            case 0:
                int i2 = jtaVar.k;
                ao4[] ao4VarArr = jtaVar.c;
                if (ao4VarArr[i] == null) {
                    ao4VarArr[i] = new ao4(i2);
                }
                Bitmap bitmap = jtaVar.e;
                if (bitmap == null) {
                    jtaVar.e = Bitmap.createBitmap(i2, i2, Bitmap.Config.ALPHA_8);
                    jtaVar.f = new Canvas(jtaVar.e);
                } else {
                    bitmap.eraseColor(0);
                }
                jtaVar.a(jtaVar.f, jtaVar.o);
                Utilities.copyBitmaps(jtaVar.e, (Bitmap) ao4VarArr[i].b);
                hl.d3(new ita(jtaVar, i, (byte) 1));
                return;
            default:
                jtaVar.d = i;
                jtaVar.g.setShader((BitmapShader) jtaVar.c[i].c);
                jtaVar.j = false;
                jtaVar.p = true;
                return;
        }
    }
}
