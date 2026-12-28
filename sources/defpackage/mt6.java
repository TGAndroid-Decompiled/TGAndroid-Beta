package defpackage;

import android.content.Context;
public final class mt6 implements qt6 {
    public final byte a;
    public final Context b;
    public final dt4 c;

    public mt6(Context context, dt4 dt4Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = dt4Var;
    }

    @Override
    public final int a(Object obj) {
        byte b = this.a;
        dt4 dt4Var = this.c;
        Context context = this.b;
        it6 it6Var = (it6) obj;
        switch (b) {
            case 0:
                String str = it6Var.b;
                if ((!str.equals(dt4Var.t) && !str.equals(rt6.c(dt4Var))) || !it6Var.c(context, dt4Var, false) || !it6Var.d(dt4Var)) {
                    return 0;
                }
                return 1;
            default:
                return it6Var.e(context, dt4Var) ? 1 : 0;
        }
    }
}
