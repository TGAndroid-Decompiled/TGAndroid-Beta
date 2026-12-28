package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class ee implements d8f {
    public final byte a;
    public final ze b;

    public ee(ze zeVar, byte b) {
        this.a = b;
        this.b = zeVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ze zeVar = this.b;
        switch (b) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                if (bitmap != null) {
                    y65 y65Var = new y65();
                    zeVar.F0 = y65Var;
                    y65Var.b(bitmap);
                    Matrix matrix = new Matrix();
                    Point point = nm.q;
                    matrix.setScale(point.x / bitmap.getWidth(), ((point.y + nm.m) + nm.n) / bitmap.getHeight());
                    zeVar.F0.c(matrix);
                    zeVar.G0.set(matrix);
                    y65 y65Var2 = zeVar.F0;
                    kn0 kn0Var = new kn0(y65Var2, y65Var2, y65Var2);
                    me meVar = zeVar.b1;
                    nn0 nn0Var = new nn0(zeVar.S0);
                    nn0Var.e = new fe(zeVar);
                    nn0Var.d(0, 0);
                    nn0Var.f(0, 0);
                    nn0Var.e(0, 0);
                    zeVar.H0 = kn0Var.c(meVar, nn0Var, false);
                    zeVar.b1.invalidate();
                    return;
                }
                return;
            case 1:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                nm.h3(new vm6(zeVar, (Float) obj, (byte) 15));
                return;
            default:
                String str = (String) obj;
                if (str != null) {
                    f7f.j(f7f.k(), str);
                    return;
                } else {
                    zeVar.r(300L);
                    return;
                }
        }
    }
}
