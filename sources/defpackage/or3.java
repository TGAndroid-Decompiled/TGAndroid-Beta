package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
public final class or3 implements Runnable {
    public final byte a;
    public final pr3 b;

    public or3(pr3 pr3Var, byte b) {
        this.a = b;
        this.b = pr3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pr3 pr3Var = this.b;
        switch (b) {
            case 0:
                try {
                    int i = pr3Var.x + 0;
                    Bitmap bitmap = pr3Var.b;
                    if (bitmap == null || bitmap.getWidth() != pr3Var.y || pr3Var.b.getHeight() != i) {
                        Bitmap bitmap2 = pr3Var.b;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        pr3Var.b = Bitmap.createBitmap(pr3Var.y, i, Bitmap.Config.ARGB_8888);
                        pr3Var.c = new Canvas(pr3Var.b);
                    }
                    pr3Var.b.eraseColor(0);
                    pr3Var.c.save();
                    pr3Var.c.translate(0.0f, 0);
                    pr3Var.c(pr3Var.c);
                    pr3Var.c.restore();
                    pr3Var.b.prepareToDraw();
                } catch (Exception e) {
                    yc4.g(e, true);
                    pr3Var.F = true;
                }
                gl.d3(pr3Var.I);
                return;
            default:
                pr3Var.f = false;
                pr3Var.g();
                if (!pr3Var.a) {
                    pr3Var.j();
                    return;
                } else if (pr3Var.w == pr3Var.K) {
                    pr3Var.H = true;
                    return;
                } else {
                    return;
                }
        }
    }
}
