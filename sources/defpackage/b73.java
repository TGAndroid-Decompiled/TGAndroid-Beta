package defpackage;

import android.content.Context;
public final class b73 implements r7d {
    public Context a;

    public b73(Context context) {
        this.a = context;
    }

    @Override
    public final Object a() {
        return this.a;
    }

    public final c73 b() {
        Context context = this.a;
        if (context != null) {
            ?? obj = new Object();
            obj.a = xq3.a(jhd.a);
            js5 js5Var = new js5(context);
            obj.b = js5Var;
            obj.c = xq3.a(new do4(js5Var, new h33(js5Var, (byte) 0), (byte) 11));
            js5 js5Var2 = obj.b;
            obj.d = new et8(js5Var2, (byte) 9);
            jz8 a = xq3.a(new pk4(obj.d, xq3.a(new h33(js5Var2, (byte) 1)), (byte) 23));
            obj.e = a;
            iaf iafVar = new iaf((byte) 25);
            js5 js5Var3 = obj.b;
            gq9 gq9Var = new gq9(js5Var3, a, iafVar, (byte) 3);
            jz8 jz8Var = obj.a;
            jz8 jz8Var2 = obj.c;
            hn2 hn2Var = new hn2(jz8Var, jz8Var2, gq9Var, a, a, (byte) 5);
            ?? obj2 = new Object();
            obj2.a = js5Var3;
            obj2.b = jz8Var2;
            obj2.c = a;
            obj2.d = gq9Var;
            obj2.e = jz8Var;
            obj2.f = a;
            obj2.h = a;
            obj.f = xq3.a(new gq9(hn2Var, (Object) obj2, new t1d(jz8Var, a, gq9Var, a, (byte) 19), (byte) 10));
            return obj;
        }
        String canonicalName = Context.class.getCanonicalName();
        throw new IllegalStateException(canonicalName + " must be set");
    }
}
