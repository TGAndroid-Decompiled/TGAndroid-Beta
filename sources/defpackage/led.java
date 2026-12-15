package defpackage;

import android.content.Context;
public final class led {
    public static final led b;
    public q53 a;

    static {
        ?? obj = new Object();
        obj.a = null;
        b = obj;
    }

    public static q53 a(Context context) {
        q53 q53Var;
        led ledVar = b;
        synchronized (ledVar) {
            q53Var = ledVar.a;
            if (q53Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                q53Var = new q53(context, (byte) 1);
                ledVar.a = q53Var;
            }
        }
        return q53Var;
    }
}
