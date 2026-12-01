package defpackage;

import android.os.Build;
public final class ay extends p8d {
    public final byte J;
    public final Object K;

    public ay(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.J = b;
        this.K = obj;
    }

    @Override
    public final f8d b(f8d f8dVar) {
        v7d r7dVar;
        byte b = this.J;
        Object obj = this.K;
        switch (b) {
            case 0:
                if (f8dVar != null && !((jy) obj).i(f8dVar)) {
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 34) {
                        r7dVar = new u7d(f8dVar);
                    } else if (i >= 30) {
                        r7dVar = new t7d(f8dVar);
                    } else if (i >= 29) {
                        r7dVar = new s7d(f8dVar);
                    } else {
                        r7dVar = new r7d(f8dVar);
                    }
                    r7dVar.c(8, kt5.e);
                    return r7dVar.b();
                }
                return f8dVar;
            default:
                return ((ov1) obj).Q6(f8dVar);
        }
    }
}
