package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class hd implements yvc {
    public final byte a;
    public final ee b;

    public hd(ee eeVar, byte b) {
        this.a = b;
        this.b = eeVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ee eeVar = this.b;
        switch (b) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                if (bitmap != null) {
                    x95 x95Var = new x95();
                    eeVar.F0 = x95Var;
                    x95Var.c(bitmap);
                    Matrix matrix = new Matrix();
                    Point point = cm.q;
                    matrix.setScale(point.x / bitmap.getWidth(), ((point.y + cm.m) + cm.n) / bitmap.getHeight());
                    eeVar.F0.d(matrix);
                    eeVar.G0.set(matrix);
                    x95 x95Var2 = eeVar.F0;
                    jn0 jn0Var = new jn0(x95Var2, x95Var2, x95Var2);
                    qd qdVar = eeVar.b1;
                    nn0 nn0Var = new nn0(eeVar.S0);
                    nn0Var.e = new id(eeVar);
                    nn0Var.b(0, 0);
                    nn0Var.d(0, 0);
                    nn0Var.c(0, 0);
                    eeVar.H0 = jn0Var.c(qdVar, nn0Var, false);
                    eeVar.b1.invalidate();
                    return;
                }
                return;
            default:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                cm.f3(new ps6(eeVar, (Float) obj, (byte) 14));
                return;
        }
    }
}
