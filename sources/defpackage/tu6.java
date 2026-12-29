package defpackage;

import android.content.Context;
public final class tu6 implements xu6 {
    public final byte a;
    public final Context b;
    public final et4 c;

    public tu6(Context context, et4 et4Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = et4Var;
    }

    @Override
    public final int a(Object obj) {
        byte b = this.a;
        et4 et4Var = this.c;
        Context context = this.b;
        pu6 pu6Var = (pu6) obj;
        switch (b) {
            case 0:
                String str = pu6Var.b;
                if ((!str.equals(et4Var.t) && !str.equals(yu6.c(et4Var))) || !pu6Var.c(context, et4Var, false) || !pu6Var.d(et4Var)) {
                    return 0;
                }
                return 1;
            default:
                return pu6Var.e(context, et4Var) ? 1 : 0;
        }
    }
}
