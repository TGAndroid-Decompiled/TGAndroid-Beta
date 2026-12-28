package defpackage;

import android.content.Context;
public final class a1g {
    public static final a1g b;
    public cl0 a;

    static {
        ?? obj = new Object();
        obj.a = null;
        b = obj;
    }

    public static cl0 a(Context context) {
        cl0 cl0Var;
        a1g a1gVar = b;
        synchronized (a1gVar) {
            cl0Var = a1gVar.a;
            if (cl0Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                cl0Var = new cl0(context, false);
                a1gVar.a = cl0Var;
            }
        }
        return cl0Var;
    }
}
