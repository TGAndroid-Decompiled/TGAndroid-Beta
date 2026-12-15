package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
public final class bu3 implements Runnable {
    public final byte a;
    public final cu3 b;

    public bu3(cu3 cu3Var, byte b) {
        this.a = b;
        this.b = cu3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cu3 cu3Var = this.b;
        switch (b) {
            case 0:
                try {
                    int i = cu3Var.x + 0;
                    Bitmap bitmap = cu3Var.b;
                    if (bitmap == null || bitmap.getWidth() != cu3Var.y || cu3Var.b.getHeight() != i) {
                        Bitmap bitmap2 = cu3Var.b;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        cu3Var.b = Bitmap.createBitmap(cu3Var.y, i, Bitmap.Config.ARGB_8888);
                        cu3Var.c = new Canvas(cu3Var.b);
                    }
                    cu3Var.b.eraseColor(0);
                    cu3Var.c.save();
                    cu3Var.c.translate(0.0f, 0);
                    cu3Var.c(cu3Var.c);
                    cu3Var.c.restore();
                    cu3Var.b.prepareToDraw();
                } catch (Exception e) {
                    zf4.g(e, true);
                    cu3Var.F = true;
                }
                bm.f3(cu3Var.I);
                return;
            default:
                cu3Var.f = false;
                cu3Var.g();
                if (!cu3Var.a) {
                    cu3Var.j();
                    return;
                } else if (cu3Var.w == cu3Var.K) {
                    cu3Var.H = true;
                    return;
                } else {
                    return;
                }
        }
    }
}
