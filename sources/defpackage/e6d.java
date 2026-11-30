package defpackage;

import android.content.Context;
public final class e6d {
    public static final e6d b;
    public aj4 a;

    static {
        ?? obj = new Object();
        obj.a = null;
        b = obj;
    }

    public static aj4 a(Context context) {
        aj4 aj4Var;
        e6d e6dVar = b;
        synchronized (e6dVar) {
            aj4Var = e6dVar.a;
            if (aj4Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                aj4Var = new aj4(context);
                e6dVar.a = aj4Var;
            }
        }
        return aj4Var;
    }
}
