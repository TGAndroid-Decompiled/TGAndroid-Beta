package defpackage;

import android.os.Bundle;
import java.util.HashSet;
public final class b27 {
    public static final aha f;
    public static final aha g;
    public static final qn8 h;
    public static final qn8 i;
    public final aha a;
    public final qn8 b;
    public final bu5 c;
    public final bu5 d;
    public final Bundle e;

    static {
        int i2;
        HashSet hashSet = new HashSet();
        dh9 dh9Var = zga.d;
        int i3 = 0;
        while (true) {
            int i4 = dh9Var.d;
            i2 = dh9Var.d;
            if (i3 >= i4) {
                break;
            }
            hashSet.add(new zga(((Integer) dh9Var.get(i3)).intValue()));
            i3++;
        }
        dh9 dh9Var2 = zga.e;
        for (int i5 = 0; i5 < dh9Var2.d; i5++) {
            hashSet.add(new zga(((Integer) dh9Var2.get(i5)).intValue()));
        }
        f = new aha(hashSet);
        HashSet hashSet2 = new HashSet();
        for (int i6 = 0; i6 < i2; i6++) {
            hashSet2.add(new zga(((Integer) dh9Var.get(i6)).intValue()));
        }
        g = new aha(hashSet2);
        tf8 tf8Var = new tf8((byte) 19);
        dh9 dh9Var3 = zga.f;
        tf8Var.S(dh9Var3);
        tf8Var.S(zga.g);
        tf8Var.S(zga.d);
        tf8Var.S(zga.e);
        new aha((HashSet) tf8Var.b);
        HashSet hashSet3 = new HashSet();
        for (int i7 = 0; i7 < dh9Var3.d; i7++) {
            hashSet3.add(new zga(((Integer) dh9Var3.get(i7)).intValue()));
        }
        for (int i8 = 0; i8 < i2; i8++) {
            hashSet3.add(new zga(((Integer) dh9Var.get(i8)).intValue()));
        }
        new aha(hashSet3);
        pn8 pn8Var = new pn8();
        sn4 sn4Var = pn8.b;
        w41 w41Var = pn8Var.a;
        w41Var.c(sn4Var);
        w41Var.c(pn8.c);
        h = pn8Var.b();
        pn8 pn8Var2 = new pn8();
        pn8Var2.a.c(sn4Var);
        i = pn8Var2.b();
    }

    public b27(aha ahaVar, qn8 qn8Var, bu5 bu5Var, bu5 bu5Var2, Bundle bundle) {
        this.a = ahaVar;
        this.b = qn8Var;
        this.c = bu5Var;
        this.d = bu5Var2;
        this.e = bundle;
    }
}
