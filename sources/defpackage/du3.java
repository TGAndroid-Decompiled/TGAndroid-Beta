package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
public final class du3 implements Runnable {
    public final byte a;
    public final eu3 b;

    public du3(eu3 eu3Var, byte b) {
        this.a = b;
        this.b = eu3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eu3 eu3Var = this.b;
        switch (b) {
            case 0:
                try {
                    int i = eu3Var.x + 0;
                    Bitmap bitmap = eu3Var.b;
                    if (bitmap == null || bitmap.getWidth() != eu3Var.y || eu3Var.b.getHeight() != i) {
                        Bitmap bitmap2 = eu3Var.b;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        eu3Var.b = Bitmap.createBitmap(eu3Var.y, i, Bitmap.Config.ARGB_8888);
                        eu3Var.c = new Canvas(eu3Var.b);
                    }
                    eu3Var.b.eraseColor(0);
                    eu3Var.c.save();
                    eu3Var.c.translate(0.0f, 0);
                    eu3Var.c(eu3Var.c);
                    eu3Var.c.restore();
                    eu3Var.b.prepareToDraw();
                } catch (Exception e) {
                    bg4.g(e, true);
                    eu3Var.F = true;
                }
                bm.f3(eu3Var.I);
                return;
            default:
                eu3Var.f = false;
                eu3Var.g();
                if (!eu3Var.a) {
                    eu3Var.j();
                    return;
                } else if (eu3Var.w == eu3Var.K) {
                    eu3Var.H = true;
                    return;
                } else {
                    return;
                }
        }
    }
}
