package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
public final class ht3 implements Runnable {
    public final byte a;
    public final it3 b;

    public ht3(it3 it3Var, byte b) {
        this.a = b;
        this.b = it3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        it3 it3Var = this.b;
        switch (b) {
            case 0:
                try {
                    int i = it3Var.x + 0;
                    Bitmap bitmap = it3Var.b;
                    if (bitmap == null || bitmap.getWidth() != it3Var.y || it3Var.b.getHeight() != i) {
                        Bitmap bitmap2 = it3Var.b;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        it3Var.b = Bitmap.createBitmap(it3Var.y, i, Bitmap.Config.ARGB_8888);
                        it3Var.c = new Canvas(it3Var.b);
                    }
                    it3Var.b.eraseColor(0);
                    it3Var.c.save();
                    it3Var.c.translate(0.0f, 0);
                    it3Var.c(it3Var.c);
                    it3Var.c.restore();
                    it3Var.b.prepareToDraw();
                } catch (Exception e) {
                    ef4.g(e, true);
                    it3Var.F = true;
                }
                pl.e3(it3Var.I);
                return;
            default:
                it3Var.f = false;
                it3Var.g();
                if (!it3Var.a) {
                    it3Var.j();
                    return;
                } else if (it3Var.w == it3Var.K) {
                    it3Var.H = true;
                    return;
                } else {
                    return;
                }
        }
    }
}
