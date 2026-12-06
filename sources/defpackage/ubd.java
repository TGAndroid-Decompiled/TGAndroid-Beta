package defpackage;

import android.content.Context;
public final class ubd {
    public static final ubd b;
    public x73 a;

    static {
        ?? obj = new Object();
        obj.a = null;
        b = obj;
    }

    public static x73 a(Context context) {
        x73 x73Var;
        ubd ubdVar = b;
        synchronized (ubdVar) {
            x73 x73Var2 = ubdVar.a;
            x73Var = x73Var2;
            if (x73Var2 == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                ?? obj = new Object();
                obj.a = context;
                ubdVar.a = obj;
                x73Var = obj;
            }
        }
        return x73Var;
    }
}
