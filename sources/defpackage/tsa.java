package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.messenger.Utilities;
public final class tsa implements Runnable {
    public final byte a;
    public final usa b;
    public final int c;

    public tsa(usa usaVar, int i, byte b) {
        this.a = b;
        this.b = usaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        usa usaVar = this.b;
        switch (b) {
            case 0:
                int i2 = usaVar.k;
                xc9[] xc9VarArr = usaVar.c;
                if (xc9VarArr[i] == null) {
                    xc9VarArr[i] = new xc9(i2);
                }
                Bitmap bitmap = usaVar.e;
                if (bitmap == null) {
                    usaVar.e = Bitmap.createBitmap(i2, i2, Bitmap.Config.ALPHA_8);
                    usaVar.f = new Canvas(usaVar.e);
                } else {
                    bitmap.eraseColor(0);
                }
                usaVar.a(usaVar.f);
                Utilities.copyBitmaps(usaVar.e, (Bitmap) xc9VarArr[i].b);
                pm.h3(new tsa(usaVar, i, (byte) 1));
                return;
            default:
                usaVar.d = i;
                usaVar.g.setShader((BitmapShader) usaVar.c[i].c);
                usaVar.j = false;
                return;
        }
    }
}
