package defpackage;

import android.content.Context;
public final class lrd {
    public static final lrd b;
    public zl0 a;

    static {
        ?? obj = new Object();
        obj.a = null;
        b = obj;
    }

    public static zl0 a(Context context) {
        zl0 zl0Var;
        lrd lrdVar = b;
        synchronized (lrdVar) {
            zl0Var = lrdVar.a;
            if (zl0Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                zl0Var = new zl0(context, false);
                lrdVar.a = zl0Var;
            }
        }
        return zl0Var;
    }
}
