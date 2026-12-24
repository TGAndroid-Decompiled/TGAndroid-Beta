package defpackage;

import android.content.Context;
public final class s07 implements w07 {
    public final byte a;
    public final Context b;
    public final ix4 c;

    public s07(Context context, ix4 ix4Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = ix4Var;
    }

    @Override
    public final int a(Object obj) {
        byte b = this.a;
        ix4 ix4Var = this.c;
        Context context = this.b;
        o07 o07Var = (o07) obj;
        switch (b) {
            case 0:
                String str = o07Var.b;
                if ((!str.equals(ix4Var.t) && !str.equals(x07.c(ix4Var))) || !o07Var.c(context, ix4Var, false) || !o07Var.d(ix4Var)) {
                    return 0;
                }
                return 1;
            default:
                return o07Var.e(context, ix4Var) ? 1 : 0;
        }
    }
}
