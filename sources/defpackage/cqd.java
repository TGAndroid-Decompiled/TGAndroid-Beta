package defpackage;

import android.content.Context;
public final class cqd {
    public static final cqd b;
    public zl0 a;

    static {
        ?? obj = new Object();
        obj.a = null;
        b = obj;
    }

    public static zl0 a(Context context) {
        zl0 zl0Var;
        cqd cqdVar = b;
        synchronized (cqdVar) {
            zl0Var = cqdVar.a;
            if (zl0Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                zl0Var = new zl0(context, false);
                cqdVar.a = zl0Var;
            }
        }
        return zl0Var;
    }
}
