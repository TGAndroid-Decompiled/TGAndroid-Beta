package defpackage;

import android.content.Context;
public final class b9d {
    public static final b9d b;
    public b43 a;

    static {
        ?? obj = new Object();
        obj.a = null;
        b = obj;
    }

    public static b43 a(Context context) {
        b43 b43Var;
        b9d b9dVar = b;
        synchronized (b9dVar) {
            b43Var = b9dVar.a;
            if (b43Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                b43Var = new b43(context, (byte) 1);
                b9dVar.a = b43Var;
            }
        }
        return b43Var;
    }
}
