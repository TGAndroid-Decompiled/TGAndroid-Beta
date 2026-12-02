package defpackage;

import android.os.Build;
public final class oy extends o9d {
    public final byte J;
    public final Object K;

    public oy(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.J = b;
        this.K = obj;
    }

    @Override
    public final e9d b(e9d e9dVar) {
        u8d q8dVar;
        byte b = this.J;
        Object obj = this.K;
        switch (b) {
            case 0:
                if (e9dVar != null && !((wy) obj).i(e9dVar)) {
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 34) {
                        q8dVar = new t8d(e9dVar);
                    } else if (i >= 30) {
                        q8dVar = new s8d(e9dVar);
                    } else if (i >= 29) {
                        q8dVar = new r8d(e9dVar);
                    } else {
                        q8dVar = new q8d(e9dVar);
                    }
                    q8dVar.c(8, fu5.e);
                    return q8dVar.b();
                }
                return e9dVar;
            default:
                return ((bw1) obj).Q6(e9dVar);
        }
    }
}
