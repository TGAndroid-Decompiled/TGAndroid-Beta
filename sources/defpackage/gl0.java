package defpackage;

import android.content.Context;
public final class gl0 implements jfd {
    public Context a;

    public gl0(Context context, byte b) {
        switch (b) {
            case 2:
                this.a = context;
                return;
            default:
                context.getClass();
                this.a = context;
                return;
        }
    }

    public static int c(defpackage.is4 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gl0.c(is4):int");
    }

    @Override
    public final Object a() {
        return this.a;
    }

    public final p83 b() {
        Context context = this.a;
        if (context != null) {
            ?? obj = new Object();
            obj.a = qs3.a(dpd.a);
            pd3 pd3Var = new pd3(context, (byte) 16);
            obj.b = pd3Var;
            obj.c = qs3.a(new yt4(pd3Var, new u43(pd3Var, (byte) 0), (byte) 10));
            pd3 pd3Var2 = obj.b;
            obj.d = new s89(pd3Var2, (byte) 7);
            a69 a = qs3.a(new yt4(obj.d, qs3.a(new u43(pd3Var2, (byte) 1)), (byte) 26));
            obj.e = a;
            aif aifVar = new aif((byte) 25);
            pd3 pd3Var3 = obj.b;
            cn9 cn9Var = new cn9(pd3Var3, a, aifVar, false, (byte) 5);
            a69 a69Var = obj.a;
            a69 a69Var2 = obj.c;
            obj.f = qs3.a(new cn9(new mo2(a69Var, a69Var2, cn9Var, a, a, (byte) 4), new z7c(pd3Var3, a69Var2, a, cn9Var, a69Var, a, a), new aia(a69Var, a, cn9Var, a, false, (byte) 20), false, (byte) 12));
            return obj;
        }
        String canonicalName = Context.class.getCanonicalName();
        throw new IllegalStateException(canonicalName + " must be set");
    }
}
