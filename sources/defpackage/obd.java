package defpackage;

import android.content.Context;
public final class obd {
    public static final obd b;
    public uk0 a;

    static {
        ?? obj = new Object();
        obj.a = null;
        b = obj;
    }

    public static uk0 a(Context context) {
        uk0 uk0Var;
        obd obdVar = b;
        synchronized (obdVar) {
            uk0Var = obdVar.a;
            if (uk0Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                uk0Var = new uk0(context, false);
                obdVar.a = uk0Var;
            }
        }
        return uk0Var;
    }
}
