package defpackage;

import android.os.Build;
public final class oy extends n9d {
    public final byte J;
    public final Object K;

    public oy(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.J = b;
        this.K = obj;
    }

    @Override
    public final d9d b(d9d d9dVar) {
        t8d p8dVar;
        byte b = this.J;
        Object obj = this.K;
        switch (b) {
            case 0:
                if (d9dVar != null && !((wy) obj).i(d9dVar)) {
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 34) {
                        p8dVar = new s8d(d9dVar);
                    } else if (i >= 30) {
                        p8dVar = new r8d(d9dVar);
                    } else if (i >= 29) {
                        p8dVar = new q8d(d9dVar);
                    } else {
                        p8dVar = new p8d(d9dVar);
                    }
                    p8dVar.c(8, eu5.e);
                    return p8dVar.b();
                }
                return d9dVar;
            default:
                return ((bw1) obj).Q6(d9dVar);
        }
    }
}
