package defpackage;

import android.content.Context;
public final class v4g {
    public static final v4g b;
    public cl0 a;

    static {
        ?? obj = new Object();
        obj.a = null;
        b = obj;
    }

    public static cl0 a(Context context) {
        cl0 cl0Var;
        v4g v4gVar = b;
        synchronized (v4gVar) {
            cl0Var = v4gVar.a;
            if (cl0Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                cl0Var = new cl0(context, false);
                v4gVar.a = cl0Var;
            }
        }
        return cl0Var;
    }
}
