package defpackage;

import android.content.Context;
public final class qaf {
    public static final qaf b;
    public wl0 a;

    static {
        ?? obj = new Object();
        obj.a = null;
        b = obj;
    }

    public static wl0 a(Context context) {
        wl0 wl0Var;
        qaf qafVar = b;
        synchronized (qafVar) {
            wl0Var = qafVar.a;
            if (wl0Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                wl0Var = new wl0(context, (byte) 2);
                qafVar.a = wl0Var;
            }
        }
        return wl0Var;
    }
}
