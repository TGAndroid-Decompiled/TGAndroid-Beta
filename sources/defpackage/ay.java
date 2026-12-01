package defpackage;

import android.os.Build;
public final class ay extends l8d {
    public final byte J;
    public final Object K;

    public ay(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.J = b;
        this.K = obj;
    }

    @Override
    public final b8d b(b8d b8dVar) {
        r7d n7dVar;
        byte b = this.J;
        Object obj = this.K;
        switch (b) {
            case 0:
                if (b8dVar != null && !((jy) obj).i(b8dVar)) {
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 34) {
                        n7dVar = new q7d(b8dVar);
                    } else if (i >= 30) {
                        n7dVar = new p7d(b8dVar);
                    } else if (i >= 29) {
                        n7dVar = new o7d(b8dVar);
                    } else {
                        n7dVar = new n7d(b8dVar);
                    }
                    n7dVar.c(8, kt5.e);
                    return n7dVar.b();
                }
                return b8dVar;
            default:
                return ((ov1) obj).P6(b8dVar);
        }
    }
}
