package defpackage;

import android.content.Context;
public final class k07 implements o07 {
    public final byte a;
    public final Context b;
    public final cx4 c;

    public k07(Context context, cx4 cx4Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = cx4Var;
    }

    @Override
    public final int a(Object obj) {
        byte b = this.a;
        cx4 cx4Var = this.c;
        Context context = this.b;
        g07 g07Var = (g07) obj;
        switch (b) {
            case 0:
                String str = g07Var.b;
                if ((!str.equals(cx4Var.t) && !str.equals(p07.c(cx4Var))) || !g07Var.c(context, cx4Var, false) || !g07Var.d(cx4Var)) {
                    return 0;
                }
                return 1;
            default:
                return g07Var.e(context, cx4Var) ? 1 : 0;
        }
    }
}
