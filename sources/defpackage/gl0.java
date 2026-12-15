package defpackage;

import android.content.Context;
public final class gl0 implements yed {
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

    public static int c(defpackage.fs4 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gl0.c(fs4):int");
    }

    @Override
    public final Object a() {
        return this.a;
    }

    public final p83 b() {
        Context context = this.a;
        if (context != null) {
            ?? obj = new Object();
            obj.a = ns3.a(rod.a);
            pd3 pd3Var = new pd3(context, (byte) 16);
            obj.b = pd3Var;
            obj.c = ns3.a(new vt4(pd3Var, new u43(pd3Var, (byte) 0), (byte) 10));
            pd3 pd3Var2 = obj.b;
            obj.d = new o89(pd3Var2, (byte) 7);
            w59 a = ns3.a(new vt4(obj.d, ns3.a(new u43(pd3Var2, (byte) 1)), (byte) 26));
            obj.e = a;
            ohf ohfVar = new ohf((byte) 25);
            pd3 pd3Var3 = obj.b;
            ym9 ym9Var = new ym9(pd3Var3, a, ohfVar, false, (byte) 5);
            w59 w59Var = obj.a;
            w59 w59Var2 = obj.c;
            obj.f = ns3.a(new ym9(new mo2(w59Var, w59Var2, ym9Var, a, a, (byte) 4), new q7c(pd3Var3, w59Var2, a, ym9Var, w59Var, a, a), new wha(w59Var, a, ym9Var, a, false, (byte) 20), false, (byte) 12));
            return obj;
        }
        String canonicalName = Context.class.getCanonicalName();
        throw new IllegalStateException(canonicalName + " must be set");
    }
}
