package defpackage;

import android.os.Build;
public final class uy extends ibd {
    public final byte J;
    public final Object K;

    public uy(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.J = b;
        this.K = obj;
    }

    @Override
    public final zad b(zad zadVar) {
        pad ladVar;
        byte b = this.J;
        Object obj = this.K;
        switch (b) {
            case 0:
                if (zadVar != null && !((cz) obj).i(zadVar)) {
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 34) {
                        ladVar = new oad(zadVar);
                    } else if (i >= 30) {
                        ladVar = new nad(zadVar);
                    } else if (i >= 29) {
                        ladVar = new mad(zadVar);
                    } else {
                        ladVar = new lad(zadVar);
                    }
                    ladVar.c(8, uu5.e);
                    return ladVar.b();
                }
                return zadVar;
            default:
                return ((gw1) obj).Q6(zadVar);
        }
    }
}
