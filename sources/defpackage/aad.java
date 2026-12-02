package defpackage;

import android.content.Context;
public final class aad {
    public static final aad b;
    public u43 a;

    static {
        ?? obj = new Object();
        obj.a = null;
        b = obj;
    }

    public static u43 a(Context context) {
        u43 u43Var;
        aad aadVar = b;
        synchronized (aadVar) {
            u43Var = aadVar.a;
            if (u43Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                u43Var = new u43(context, false);
                aadVar.a = u43Var;
            }
        }
        return u43Var;
    }
}
