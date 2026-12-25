package defpackage;

import android.content.Context;
public final class d07 implements h07 {
    public final byte a;
    public final Context b;
    public final gx4 c;

    public d07(Context context, gx4 gx4Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = gx4Var;
    }

    @Override
    public final int a(Object obj) {
        byte b = this.a;
        gx4 gx4Var = this.c;
        Context context = this.b;
        zz6 zz6Var = (zz6) obj;
        switch (b) {
            case 0:
                String str = zz6Var.b;
                if ((!str.equals(gx4Var.t) && !str.equals(i07.c(gx4Var))) || !zz6Var.c(context, gx4Var, false) || !zz6Var.d(gx4Var)) {
                    return 0;
                }
                return 1;
            default:
                return zz6Var.e(context, gx4Var) ? 1 : 0;
        }
    }
}
