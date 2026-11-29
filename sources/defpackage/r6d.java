package defpackage;

import android.content.Context;
public final class r6d {
    public static final r6d b;
    public vk0 a;

    static {
        ?? obj = new Object();
        obj.a = null;
        b = obj;
    }

    public static vk0 a(Context context) {
        vk0 vk0Var;
        r6d r6dVar = b;
        synchronized (r6dVar) {
            vk0Var = r6dVar.a;
            if (vk0Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                vk0Var = new vk0(context, 0);
                r6dVar.a = vk0Var;
            }
        }
        return vk0Var;
    }
}
