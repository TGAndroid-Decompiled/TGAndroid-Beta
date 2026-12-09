package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
public final class pt3 implements Runnable {
    public final byte a;
    public final qt3 b;

    public pt3(qt3 qt3Var, byte b) {
        this.a = b;
        this.b = qt3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qt3 qt3Var = this.b;
        switch (b) {
            case 0:
                try {
                    int i = qt3Var.x + 0;
                    Bitmap bitmap = qt3Var.b;
                    if (bitmap == null || bitmap.getWidth() != qt3Var.y || qt3Var.b.getHeight() != i) {
                        Bitmap bitmap2 = qt3Var.b;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        qt3Var.b = Bitmap.createBitmap(qt3Var.y, i, Bitmap.Config.ARGB_8888);
                        qt3Var.c = new Canvas(qt3Var.b);
                    }
                    qt3Var.b.eraseColor(0);
                    qt3Var.c.save();
                    qt3Var.c.translate(0.0f, 0);
                    qt3Var.c(qt3Var.c);
                    qt3Var.c.restore();
                    qt3Var.b.prepareToDraw();
                } catch (Exception e) {
                    mf4.g(e, true);
                    qt3Var.F = true;
                }
                bm.f3(qt3Var.I);
                return;
            default:
                qt3Var.f = false;
                qt3Var.g();
                if (!qt3Var.a) {
                    qt3Var.j();
                    return;
                } else if (qt3Var.w == qt3Var.K) {
                    qt3Var.H = true;
                    return;
                } else {
                    return;
                }
        }
    }
}
