package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
public final class gt3 implements Runnable {
    public final byte a;
    public final ht3 b;

    public gt3(ht3 ht3Var, byte b) {
        this.a = b;
        this.b = ht3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ht3 ht3Var = this.b;
        switch (b) {
            case 0:
                try {
                    int i = ht3Var.x + 0;
                    Bitmap bitmap = ht3Var.b;
                    if (bitmap == null || bitmap.getWidth() != ht3Var.y || ht3Var.b.getHeight() != i) {
                        Bitmap bitmap2 = ht3Var.b;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        ht3Var.b = Bitmap.createBitmap(ht3Var.y, i, Bitmap.Config.ARGB_8888);
                        ht3Var.c = new Canvas(ht3Var.b);
                    }
                    ht3Var.b.eraseColor(0);
                    ht3Var.c.save();
                    ht3Var.c.translate(0.0f, 0);
                    ht3Var.c(ht3Var.c);
                    ht3Var.c.restore();
                    ht3Var.b.prepareToDraw();
                } catch (Exception e) {
                    ve4.g(e, true);
                    ht3Var.F = true;
                }
                pl.e3(ht3Var.I);
                return;
            default:
                ht3Var.f = false;
                ht3Var.g();
                if (!ht3Var.a) {
                    ht3Var.j();
                    return;
                } else if (ht3Var.w == ht3Var.K) {
                    ht3Var.H = true;
                    return;
                } else {
                    return;
                }
        }
    }
}
