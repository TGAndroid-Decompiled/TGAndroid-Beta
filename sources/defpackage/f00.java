package defpackage;

import android.os.Build;
public final class f00 extends qpd {
    public final byte M;
    public final Object N;

    public f00(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.M = b;
        this.N = obj;
    }

    @Override
    public final ipd b(ipd ipdVar) {
        yod uodVar;
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 0:
                if (ipdVar != null && !((o00) obj).i(ipdVar)) {
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 34) {
                        uodVar = new xod(ipdVar);
                    } else if (i >= 30) {
                        uodVar = new wod(ipdVar);
                    } else if (i >= 29) {
                        uodVar = new vod(ipdVar);
                    } else {
                        uodVar = new uod(ipdVar);
                    }
                    uodVar.c(8, x26.e);
                    return uodVar.b();
                }
                return ipdVar;
            default:
                return ((wx1) obj).X6(ipdVar);
        }
    }
}
