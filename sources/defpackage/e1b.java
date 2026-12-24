package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.messenger.Utilities;
public final class e1b implements Runnable {
    public final byte a;
    public final f1b b;
    public final int c;

    public e1b(f1b f1bVar, int i, byte b) {
        this.a = b;
        this.b = f1bVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        f1b f1bVar = this.b;
        switch (b) {
            case 0:
                int i2 = f1bVar.k;
                fn4[] fn4VarArr = f1bVar.c;
                if (fn4VarArr[i] == null) {
                    fn4VarArr[i] = new fn4(i2);
                }
                Bitmap bitmap = f1bVar.e;
                if (bitmap == null) {
                    f1bVar.e = Bitmap.createBitmap(i2, i2, Bitmap.Config.ALPHA_8);
                    f1bVar.f = new Canvas(f1bVar.e);
                } else {
                    bitmap.eraseColor(0);
                }
                f1bVar.a(f1bVar.f);
                Utilities.copyBitmaps(f1bVar.e, (Bitmap) fn4VarArr[i].b);
                bm.g3(new e1b(f1bVar, i, (byte) 1));
                return;
            default:
                f1bVar.d = i;
                f1bVar.g.setShader((BitmapShader) f1bVar.c[i].c);
                f1bVar.j = false;
                return;
        }
    }
}
