package defpackage;

import android.os.Build;
public final class py extends cbd {
    public final byte J;
    public final Object K;

    public py(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.J = b;
        this.K = obj;
    }

    @Override
    public final tad b(tad tadVar) {
        jad fadVar;
        byte b = this.J;
        Object obj = this.K;
        switch (b) {
            case 0:
                if (tadVar != null && !((xy) obj).i(tadVar)) {
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 34) {
                        fadVar = new iad(tadVar);
                    } else if (i >= 30) {
                        fadVar = new had(tadVar);
                    } else if (i >= 29) {
                        fadVar = new gad(tadVar);
                    } else {
                        fadVar = new fad(tadVar);
                    }
                    fadVar.c(8, nu5.e);
                    return fadVar.b();
                }
                return tadVar;
            default:
                return ((bw1) obj).Q6(tadVar);
        }
    }
}
