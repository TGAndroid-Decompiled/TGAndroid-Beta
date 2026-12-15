package defpackage;

import android.content.Context;
public final class gl0 implements hfd {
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

    public static int c(defpackage.hs4 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gl0.c(hs4):int");
    }

    @Override
    public final Object a() {
        return this.a;
    }

    public final p83 b() {
        Context context = this.a;
        if (context != null) {
            ?? obj = new Object();
            obj.a = ps3.a(bpd.a);
            pd3 pd3Var = new pd3(context, (byte) 16);
            obj.b = pd3Var;
            obj.c = ps3.a(new xt4(pd3Var, new u43(pd3Var, (byte) 0), (byte) 10));
            pd3 pd3Var2 = obj.b;
            obj.d = new r89(pd3Var2, (byte) 7);
            z59 a = ps3.a(new xt4(obj.d, ps3.a(new u43(pd3Var2, (byte) 1)), (byte) 26));
            obj.e = a;
            yhf yhfVar = new yhf((byte) 25);
            pd3 pd3Var3 = obj.b;
            bn9 bn9Var = new bn9(pd3Var3, a, yhfVar, false, (byte) 5);
            z59 z59Var = obj.a;
            z59 z59Var2 = obj.c;
            obj.f = ps3.a(new bn9(new mo2(z59Var, z59Var2, bn9Var, a, a, (byte) 4), new x7c(pd3Var3, z59Var2, a, bn9Var, z59Var, a, a), new zha(z59Var, a, bn9Var, a, false, (byte) 20), false, (byte) 12));
            return obj;
        }
        String canonicalName = Context.class.getCanonicalName();
        throw new IllegalStateException(canonicalName + " must be set");
    }
}
