package defpackage;

import android.content.Context;
public final class gl0 implements lfd {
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
            obj.a = qs3.a(fpd.a);
            pd3 pd3Var = new pd3(context, (byte) 16);
            obj.b = pd3Var;
            obj.c = qs3.a(new yt4(pd3Var, new u43(pd3Var, (byte) 0), (byte) 10));
            pd3 pd3Var2 = obj.b;
            obj.d = new u89(pd3Var2, (byte) 7);
            c69 a = qs3.a(new yt4(obj.d, qs3.a(new u43(pd3Var2, (byte) 1)), (byte) 26));
            obj.e = a;
            cif cifVar = new cif((byte) 25);
            pd3 pd3Var3 = obj.b;
            en9 en9Var = new en9(pd3Var3, a, cifVar, false, (byte) 5);
            c69 c69Var = obj.a;
            c69 c69Var2 = obj.c;
            obj.f = qs3.a(new en9(new mo2(c69Var, c69Var2, en9Var, a, a, (byte) 4), new b8c(pd3Var3, c69Var2, a, en9Var, c69Var, a, a), new cia(c69Var, a, en9Var, a, false, (byte) 20), false, (byte) 12));
            return obj;
        }
        String canonicalName = Context.class.getCanonicalName();
        throw new IllegalStateException(canonicalName + " must be set");
    }
}
