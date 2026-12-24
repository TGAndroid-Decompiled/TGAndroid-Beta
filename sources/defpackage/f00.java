package defpackage;

import android.os.Build;
public final class f00 extends zqd {
    public final byte M;
    public final Object N;

    public f00(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.M = b;
        this.N = obj;
    }

    @Override
    public final rqd b(rqd rqdVar) {
        hqd dqdVar;
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 0:
                if (rqdVar != null && !((o00) obj).i(rqdVar)) {
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 34) {
                        dqdVar = new gqd(rqdVar);
                    } else if (i >= 30) {
                        dqdVar = new fqd(rqdVar);
                    } else if (i >= 29) {
                        dqdVar = new eqd(rqdVar);
                    } else {
                        dqdVar = new dqd(rqdVar);
                    }
                    dqdVar.c(8, b36.e);
                    return dqdVar.b();
                }
                return rqdVar;
            default:
                return ((yx1) obj).X6(rqdVar);
        }
    }
}
