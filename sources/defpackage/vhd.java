package defpackage;

import android.content.Context;
public final class vhd {
    public static final vhd b;
    public fl0 a;

    static {
        ?? obj = new Object();
        obj.a = null;
        b = obj;
    }

    public static fl0 a(Context context) {
        fl0 fl0Var;
        vhd vhdVar = b;
        synchronized (vhdVar) {
            fl0Var = vhdVar.a;
            if (fl0Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                fl0Var = new fl0(context, (byte) 2);
                vhdVar.a = fl0Var;
            }
        }
        return fl0Var;
    }
}
