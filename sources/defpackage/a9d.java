package defpackage;

import android.content.Context;
public final class a9d {
    public static final a9d b;
    public b43 a;

    static {
        ?? obj = new Object();
        obj.a = null;
        b = obj;
    }

    public static b43 a(Context context) {
        b43 b43Var;
        a9d a9dVar = b;
        synchronized (a9dVar) {
            b43Var = a9dVar.a;
            if (b43Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                b43Var = new b43(context, (byte) 1);
                a9dVar.a = b43Var;
            }
        }
        return b43Var;
    }
}
