package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
public final class lt3 implements Runnable {
    public final byte a;
    public final mt3 b;

    public lt3(mt3 mt3Var, byte b) {
        this.a = b;
        this.b = mt3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mt3 mt3Var = this.b;
        switch (b) {
            case 0:
                try {
                    int i = mt3Var.x + 0;
                    Bitmap bitmap = mt3Var.b;
                    if (bitmap == null || bitmap.getWidth() != mt3Var.y || mt3Var.b.getHeight() != i) {
                        Bitmap bitmap2 = mt3Var.b;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        mt3Var.b = Bitmap.createBitmap(mt3Var.y, i, Bitmap.Config.ARGB_8888);
                        mt3Var.c = new Canvas(mt3Var.b);
                    }
                    mt3Var.b.eraseColor(0);
                    mt3Var.c.save();
                    mt3Var.c.translate(0.0f, 0);
                    mt3Var.c(mt3Var.c);
                    mt3Var.c.restore();
                    mt3Var.b.prepareToDraw();
                } catch (Exception e) {
                    if4.g(e, true);
                    mt3Var.F = true;
                }
                ul.e3(mt3Var.I);
                return;
            default:
                mt3Var.f = false;
                mt3Var.g();
                if (!mt3Var.a) {
                    mt3Var.j();
                    return;
                } else if (mt3Var.w == mt3Var.K) {
                    mt3Var.H = true;
                    return;
                } else {
                    return;
                }
        }
    }
}
