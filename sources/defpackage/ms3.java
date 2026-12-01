package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
public final class ms3 implements Runnable {
    public final byte a;
    public final ns3 b;

    public ms3(ns3 ns3Var, byte b) {
        this.a = b;
        this.b = ns3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ns3 ns3Var = this.b;
        switch (b) {
            case 0:
                try {
                    int i = ns3Var.x + 0;
                    Bitmap bitmap = ns3Var.b;
                    if (bitmap == null || bitmap.getWidth() != ns3Var.y || ns3Var.b.getHeight() != i) {
                        Bitmap bitmap2 = ns3Var.b;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        ns3Var.b = Bitmap.createBitmap(ns3Var.y, i, Bitmap.Config.ARGB_8888);
                        ns3Var.c = new Canvas(ns3Var.b);
                    }
                    ns3Var.b.eraseColor(0);
                    ns3Var.c.save();
                    ns3Var.c.translate(0.0f, 0);
                    ns3Var.c(ns3Var.c);
                    ns3Var.c.restore();
                    ns3Var.b.prepareToDraw();
                } catch (Exception e) {
                    ae4.g(e, true);
                    ns3Var.F = true;
                }
                gl.d3(ns3Var.I);
                return;
            default:
                ns3Var.f = false;
                ns3Var.g();
                if (!ns3Var.a) {
                    ns3Var.j();
                    return;
                } else if (ns3Var.w == ns3Var.K) {
                    ns3Var.H = true;
                    return;
                } else {
                    return;
                }
        }
    }
}
