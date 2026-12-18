package defpackage;

import android.os.Build;
public final class ez extends kod {
    public final byte M;
    public final Object N;

    public ez(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.M = b;
        this.N = obj;
    }

    @Override
    public final cod b(cod codVar) {
        snd ondVar;
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 0:
                if (codVar != null && !((mz) obj).i(codVar)) {
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 34) {
                        ondVar = new rnd(codVar);
                    } else if (i >= 30) {
                        ondVar = new qnd(codVar);
                    } else if (i >= 29) {
                        ondVar = new pnd(codVar);
                    } else {
                        ondVar = new ond(codVar);
                    }
                    ondVar.c(8, u16.e);
                    return ondVar.b();
                }
                return codVar;
            default:
                return ((zw1) obj).W6(codVar);
        }
    }
}
