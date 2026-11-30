package defpackage;

import android.content.Context;
public final class f63 implements x8d {
    public Context a;

    public f63(Context context) {
        this.a = context;
    }

    @Override
    public final Object a() {
        return this.a;
    }

    public final g63 b() {
        Context context = this.a;
        if (context != null) {
            ?? obj = new Object();
            obj.a = dq3.a(pid.a);
            rs5 rs5Var = new rs5(context);
            obj.b = rs5Var;
            obj.c = dq3.a(new wn4(rs5Var, new l23(rs5Var, (byte) 0), (byte) 12));
            rs5 rs5Var2 = obj.b;
            obj.d = new du8(rs5Var2, (byte) 9);
            j09 a = dq3.a(new ao4(obj.d, dq3.a(new l23(rs5Var2, (byte) 1)), (byte) 21));
            obj.e = a;
            obf obfVar = new obf((byte) 25);
            rs5 rs5Var3 = obj.b;
            er9 er9Var = new er9(rs5Var3, a, obfVar, (byte) 3);
            j09 j09Var = obj.a;
            j09 j09Var2 = obj.c;
            obj.f = dq3.a(new er9(new km2(j09Var, j09Var2, er9Var, a, a, (byte) 4), new m1c(rs5Var3, j09Var2, a, er9Var, j09Var, a, a), new a3d(j09Var, a, er9Var, a, (byte) 19), (byte) 10));
            return obj;
        }
        String canonicalName = Context.class.getCanonicalName();
        throw new IllegalStateException(canonicalName + " must be set");
    }
}
