package defpackage;

import android.os.Build;
public final class ay extends o8d {
    public final byte J;
    public final Object K;

    public ay(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.J = b;
        this.K = obj;
    }

    @Override
    public final e8d b(e8d e8dVar) {
        u7d q7dVar;
        byte b = this.J;
        Object obj = this.K;
        switch (b) {
            case 0:
                if (e8dVar != null && !((jy) obj).i(e8dVar)) {
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 34) {
                        q7dVar = new t7d(e8dVar);
                    } else if (i >= 30) {
                        q7dVar = new s7d(e8dVar);
                    } else if (i >= 29) {
                        q7dVar = new r7d(e8dVar);
                    } else {
                        q7dVar = new q7d(e8dVar);
                    }
                    q7dVar.c(8, lt5.e);
                    return q7dVar.b();
                }
                return e8dVar;
            default:
                return ((ov1) obj).P6(e8dVar);
        }
    }
}
