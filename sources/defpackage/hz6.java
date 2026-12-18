package defpackage;

import android.content.Context;
public final class hz6 implements lz6 {
    public final byte a;
    public final Context b;
    public final ew4 c;

    public hz6(Context context, ew4 ew4Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = ew4Var;
    }

    @Override
    public final int a(Object obj) {
        byte b = this.a;
        ew4 ew4Var = this.c;
        Context context = this.b;
        dz6 dz6Var = (dz6) obj;
        switch (b) {
            case 0:
                String str = dz6Var.b;
                if ((!str.equals(ew4Var.t) && !str.equals(mz6.c(ew4Var))) || !dz6Var.c(context, ew4Var, false) || !dz6Var.d(ew4Var)) {
                    return 0;
                }
                return 1;
            default:
                return dz6Var.e(context, ew4Var) ? 1 : 0;
        }
    }
}
