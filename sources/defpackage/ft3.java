package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
public final class ft3 implements Runnable {
    public final byte a;
    public final gt3 b;

    public ft3(gt3 gt3Var, byte b) {
        this.a = b;
        this.b = gt3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gt3 gt3Var = this.b;
        switch (b) {
            case 0:
                try {
                    int i = gt3Var.x + 0;
                    Bitmap bitmap = gt3Var.b;
                    if (bitmap == null || bitmap.getWidth() != gt3Var.y || gt3Var.b.getHeight() != i) {
                        Bitmap bitmap2 = gt3Var.b;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        gt3Var.b = Bitmap.createBitmap(gt3Var.y, i, Bitmap.Config.ARGB_8888);
                        gt3Var.c = new Canvas(gt3Var.b);
                    }
                    gt3Var.b.eraseColor(0);
                    gt3Var.c.save();
                    gt3Var.c.translate(0.0f, 0);
                    gt3Var.c(gt3Var.c);
                    gt3Var.c.restore();
                    gt3Var.b.prepareToDraw();
                } catch (Exception e) {
                    ue4.g(e, true);
                    gt3Var.F = true;
                }
                ol.d3(gt3Var.I);
                return;
            default:
                gt3Var.f = false;
                gt3Var.g();
                if (!gt3Var.a) {
                    gt3Var.j();
                    return;
                } else if (gt3Var.w == gt3Var.K) {
                    gt3Var.H = true;
                    return;
                } else {
                    return;
                }
        }
    }
}
