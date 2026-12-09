package defpackage;

import android.content.Context;
public abstract class u1f {
    public static fs2 a(String str, String str2) {
        ib0 ib0Var = new ib0(str, str2);
        es2 b = fs2.b(ib0.class);
        b.e = true;
        b.f = new ds2(ib0Var, (byte) 1);
        return b.b();
    }

    public static fs2 b(String str, hu3 hu3Var) {
        es2 b = fs2.b(ib0.class);
        b.e = true;
        b.a(ah3.b(Context.class));
        b.f = new g64(str, hu3Var, (byte) 16);
        return b.b();
    }
}
