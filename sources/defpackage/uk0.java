package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
public final class uk0 implements ocd {
    public Context a;

    public uk0(Context context, boolean z) {
        this.a = context;
    }

    public static int d(defpackage.mr4 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uk0.d(mr4):int");
    }

    @Override
    public final Object a() {
        return this.a;
    }

    public final t73 b() {
        Context context = this.a;
        if (context != null) {
            ?? obj = new Object();
            obj.a = tr3.a(imd.a);
            su5 su5Var = new su5(context);
            obj.b = su5Var;
            obj.c = tr3.a(new cq4(su5Var, new y33(su5Var, (byte) 0), (byte) 11));
            su5 su5Var2 = obj.b;
            obj.d = new mc9(su5Var2, (byte) 6);
            l39 a = tr3.a(new nm4(obj.d, tr3.a(new y33(su5Var2, (byte) 1)), (byte) 23));
            obj.e = a;
            fff fffVar = new fff((byte) 25);
            su5 su5Var3 = obj.b;
            du9 du9Var = new du9(su5Var3, a, fffVar, (byte) 3);
            l39 l39Var = obj.a;
            l39 l39Var2 = obj.c;
            obj.f = tr3.a(new du9(new rn2(l39Var, l39Var2, du9Var, a, a, (byte) 4), new c5c(su5Var3, l39Var2, a, du9Var, l39Var, a, a), new s6d(l39Var, a, du9Var, a, (byte) 19), (byte) 10));
            return obj;
        }
        String canonicalName = Context.class.getCanonicalName();
        throw new IllegalStateException(canonicalName + " must be set");
    }

    public final PackageInfo c(int i, String str) {
        return this.a.getPackageManager().getPackageInfo(str, i);
    }
}
