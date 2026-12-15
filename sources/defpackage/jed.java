package defpackage;

import android.content.Context;
public final class jed {
    public static final jed b;
    public q53 a;

    static {
        ?? obj = new Object();
        obj.a = null;
        b = obj;
    }

    public static q53 a(Context context) {
        q53 q53Var;
        jed jedVar = b;
        synchronized (jedVar) {
            q53Var = jedVar.a;
            if (q53Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                q53Var = new q53(context, (byte) 1);
                jedVar.a = q53Var;
            }
        }
        return q53Var;
    }
}
