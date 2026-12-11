package defpackage;

import android.content.Context;
public final class fcd {
    public static final fcd b;
    public c53 a;

    static {
        ?? obj = new Object();
        obj.a = null;
        b = obj;
    }

    public static c53 a(Context context) {
        c53 c53Var;
        fcd fcdVar = b;
        synchronized (fcdVar) {
            c53Var = fcdVar.a;
            if (c53Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                c53Var = new c53(context, (byte) 1);
                fcdVar.a = c53Var;
            }
        }
        return c53Var;
    }
}
