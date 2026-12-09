package defpackage;

import android.content.Context;
public final class ncd {
    public static final ncd b;
    public e53 a;

    static {
        ?? obj = new Object();
        obj.a = null;
        b = obj;
    }

    public static e53 a(Context context) {
        e53 e53Var;
        ncd ncdVar = b;
        synchronized (ncdVar) {
            e53Var = ncdVar.a;
            if (e53Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                e53Var = new e53(context, (byte) 1);
                ncdVar.a = e53Var;
            }
        }
        return e53Var;
    }
}
