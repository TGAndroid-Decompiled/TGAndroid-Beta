package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.messenger.Utilities;
public final class a8b implements Runnable {
    public final byte a;
    public final b8b b;
    public final int c;

    public a8b(b8b b8bVar, int i, byte b) {
        this.a = b;
        this.b = b8bVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        b8b b8bVar = this.b;
        switch (b) {
            case 0:
                int i2 = b8bVar.k;
                f5b[] f5bVarArr = b8bVar.c;
                if (f5bVarArr[i] == null) {
                    f5bVarArr[i] = new f5b(i2);
                }
                Bitmap bitmap = b8bVar.e;
                if (bitmap == null) {
                    b8bVar.e = Bitmap.createBitmap(i2, i2, Bitmap.Config.ALPHA_8);
                    b8bVar.f = new Canvas(b8bVar.e);
                } else {
                    bitmap.eraseColor(0);
                }
                b8bVar.a(b8bVar.f);
                Utilities.copyBitmaps(b8bVar.e, (Bitmap) f5bVarArr[i].b);
                cn.g3(new a8b(b8bVar, i, (byte) 1));
                return;
            default:
                b8bVar.d = i;
                b8bVar.g.setShader((BitmapShader) b8bVar.c[i].c);
                b8bVar.j = false;
                return;
        }
    }
}
