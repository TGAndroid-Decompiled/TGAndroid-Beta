package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class ge implements yjf {
    public final byte a;
    public final bf b;

    public ge(bf bfVar, byte b) {
        this.a = b;
        this.b = bfVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        bf bfVar = this.b;
        switch (b) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                if (bitmap != null) {
                    f45 f45Var = new f45();
                    bfVar.F0 = f45Var;
                    f45Var.b(bitmap);
                    Matrix matrix = new Matrix();
                    Point point = pm.q;
                    matrix.setScale(point.x / bitmap.getWidth(), ((point.y + pm.m) + pm.n) / bitmap.getHeight());
                    bfVar.F0.c(matrix);
                    bfVar.G0.set(matrix);
                    f45 f45Var2 = bfVar.F0;
                    en0 en0Var = new en0(f45Var2, f45Var2, f45Var2);
                    oe oeVar = bfVar.b1;
                    hn0 hn0Var = new hn0(bfVar.S0);
                    hn0Var.e = new he(bfVar);
                    hn0Var.d(0, 0);
                    hn0Var.f(0, 0);
                    hn0Var.e(0, 0);
                    bfVar.H0 = en0Var.c(oeVar, hn0Var, false);
                    bfVar.b1.invalidate();
                    return;
                }
                return;
            case 1:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                pm.h3(new mj6(bfVar, (Float) obj, (byte) 18));
                return;
            default:
                String str = (String) obj;
                if (str != null) {
                    bjf.j(bjf.k(), str);
                    return;
                } else {
                    bfVar.r(300L);
                    return;
                }
        }
    }
}
