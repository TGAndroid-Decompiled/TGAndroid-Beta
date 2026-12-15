package defpackage;

import android.content.Context;
public final class hed {
    public static final hed b;
    public q53 a;

    static {
        ?? obj = new Object();
        obj.a = null;
        b = obj;
    }

    public static q53 a(Context context) {
        q53 q53Var;
        hed hedVar = b;
        synchronized (hedVar) {
            q53Var = hedVar.a;
            if (q53Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                q53Var = new q53(context, (byte) 1);
                hedVar.a = q53Var;
            }
        }
        return q53Var;
    }
}
