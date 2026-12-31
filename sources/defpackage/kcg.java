package defpackage;

import android.content.Context;
public final class kcg {
    public static final kcg b;
    public ml0 a;

    static {
        ?? obj = new Object();
        obj.a = null;
        b = obj;
    }

    public static ml0 a(Context context) {
        ml0 ml0Var;
        kcg kcgVar = b;
        synchronized (kcgVar) {
            ml0Var = kcgVar.a;
            if (ml0Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                ml0Var = new ml0(context, false);
                kcgVar.a = ml0Var;
            }
        }
        return ml0Var;
    }
}
