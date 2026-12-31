package defpackage;

import android.os.Build;
public final class kz extends ybg {
    public final byte M;
    public final Object N;

    public kz(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.M = b;
        this.N = obj;
    }

    @Override
    public final qbg b(qbg qbgVar) {
        gbg cbgVar;
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 0:
                if (qbgVar != null && !((tz) obj).i(qbgVar)) {
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 34) {
                        cbgVar = new fbg(qbgVar);
                    } else if (i >= 30) {
                        cbgVar = new ebg(qbgVar);
                    } else if (i >= 29) {
                        cbgVar = new dbg(qbgVar);
                    } else {
                        cbgVar = new cbg(qbgVar);
                    }
                    cbgVar.c(8, ut5.e);
                    return cbgVar.b();
                }
                return qbgVar;
            default:
                return ((wu1) obj).a7(qbgVar);
        }
    }
}
