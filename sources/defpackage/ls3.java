package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
public final class ls3 implements Runnable {
    public final byte a;
    public final ms3 b;

    public ls3(ms3 ms3Var, byte b) {
        this.a = b;
        this.b = ms3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ms3 ms3Var = this.b;
        switch (b) {
            case 0:
                try {
                    int i = ms3Var.x + 0;
                    Bitmap bitmap = ms3Var.b;
                    if (bitmap == null || bitmap.getWidth() != ms3Var.y || ms3Var.b.getHeight() != i) {
                        Bitmap bitmap2 = ms3Var.b;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        ms3Var.b = Bitmap.createBitmap(ms3Var.y, i, Bitmap.Config.ARGB_8888);
                        ms3Var.c = new Canvas(ms3Var.b);
                    }
                    ms3Var.b.eraseColor(0);
                    ms3Var.c.save();
                    ms3Var.c.translate(0.0f, 0);
                    ms3Var.c(ms3Var.c);
                    ms3Var.c.restore();
                    ms3Var.b.prepareToDraw();
                } catch (Exception e) {
                    zd4.g(e, true);
                    ms3Var.F = true;
                }
                gl.d3(ms3Var.I);
                return;
            default:
                ms3Var.f = false;
                ms3Var.g();
                if (!ms3Var.a) {
                    ms3Var.j();
                    return;
                } else if (ms3Var.w == ms3Var.K) {
                    ms3Var.H = true;
                    return;
                } else {
                    return;
                }
        }
    }
}
