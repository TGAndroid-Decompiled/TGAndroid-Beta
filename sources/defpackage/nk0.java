package defpackage;

import android.content.Context;
public final class nk0 {
    public Context a;

    public nk0(Context context) {
        this.a = context.getApplicationContext();
    }

    public final k83 a() {
        Context context = this.a;
        if (context != null) {
            ?? obj = new Object();
            obj.a = ts3.a(fsd.a);
            lx5 lx5Var = new lx5(context);
            obj.b = lx5Var;
            obj.c = ts3.a(new xq4(lx5Var, new q43(lx5Var, (byte) 0), (byte) 11));
            lx5 lx5Var2 = obj.b;
            obj.d = new k59(lx5Var2, (byte) 8);
            w79 a = ts3.a(new fn4(obj.d, ts3.a(new q43(lx5Var2, (byte) 1)), (byte) 23));
            obj.e = a;
            klf klfVar = new klf((byte) 25);
            lx5 lx5Var3 = obj.b;
            on9 on9Var = new on9(lx5Var3, a, klfVar, (byte) 6);
            w79 w79Var = obj.a;
            w79 w79Var2 = obj.c;
            obj.f = ts3.a(new on9(new ko2(w79Var, w79Var2, on9Var, a, a, (byte) 3), new gt2(lx5Var3, w79Var2, a, on9Var, w79Var, a, a), new yja(w79Var, a, on9Var, a, false, (byte) 20), (byte) 14));
            return obj;
        }
        String canonicalName = Context.class.getCanonicalName();
        throw new IllegalStateException(canonicalName + " must be set");
    }
}
