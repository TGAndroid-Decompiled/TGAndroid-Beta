package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
public final class nt3 implements Runnable {
    public final byte a;
    public final ot3 b;

    public nt3(ot3 ot3Var, byte b) {
        this.a = b;
        this.b = ot3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ot3 ot3Var = this.b;
        switch (b) {
            case 0:
                try {
                    int i = ot3Var.x + 0;
                    Bitmap bitmap = ot3Var.b;
                    if (bitmap == null || bitmap.getWidth() != ot3Var.y || ot3Var.b.getHeight() != i) {
                        Bitmap bitmap2 = ot3Var.b;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        ot3Var.b = Bitmap.createBitmap(ot3Var.y, i, Bitmap.Config.ARGB_8888);
                        ot3Var.c = new Canvas(ot3Var.b);
                    }
                    ot3Var.b.eraseColor(0);
                    ot3Var.c.save();
                    ot3Var.c.translate(0.0f, 0);
                    ot3Var.c(ot3Var.c);
                    ot3Var.c.restore();
                    ot3Var.b.prepareToDraw();
                } catch (Exception e) {
                    lf4.g(e, true);
                    ot3Var.F = true;
                }
                am.f3(ot3Var.I);
                return;
            default:
                ot3Var.f = false;
                ot3Var.g();
                if (!ot3Var.a) {
                    ot3Var.j();
                    return;
                } else if (ot3Var.w == ot3Var.K) {
                    ot3Var.H = true;
                    return;
                } else {
                    return;
                }
        }
    }
}
