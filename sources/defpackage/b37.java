package defpackage;

import android.os.Bundle;
import java.util.HashSet;
public final class b37 {
    public static final qia f;
    public static final qia g;
    public static final wo8 h;
    public static final wo8 i;
    public final qia a;
    public final wo8 b;
    public final bv5 c;
    public final bv5 d;
    public final Bundle e;

    static {
        int i2;
        HashSet hashSet = new HashSet();
        li9 li9Var = pia.d;
        int i3 = 0;
        while (true) {
            int i4 = li9Var.d;
            i2 = li9Var.d;
            if (i3 >= i4) {
                break;
            }
            hashSet.add(new pia(((Integer) li9Var.get(i3)).intValue()));
            i3++;
        }
        li9 li9Var2 = pia.e;
        for (int i5 = 0; i5 < li9Var2.d; i5++) {
            hashSet.add(new pia(((Integer) li9Var2.get(i5)).intValue()));
        }
        f = new qia(hashSet);
        HashSet hashSet2 = new HashSet();
        for (int i6 = 0; i6 < i2; i6++) {
            hashSet2.add(new pia(((Integer) li9Var.get(i6)).intValue()));
        }
        g = new qia(hashSet2);
        u55 u55Var = new u55((byte) 1);
        li9 li9Var3 = pia.f;
        u55Var.a(li9Var3);
        u55Var.a(pia.g);
        u55Var.a(pia.d);
        u55Var.a(pia.e);
        new qia(u55Var.a);
        HashSet hashSet3 = new HashSet();
        for (int i7 = 0; i7 < li9Var3.d; i7++) {
            hashSet3.add(new pia(((Integer) li9Var3.get(i7)).intValue()));
        }
        for (int i8 = 0; i8 < i2; i8++) {
            hashSet3.add(new pia(((Integer) li9Var.get(i8)).intValue()));
        }
        new qia(hashSet3);
        vo8 vo8Var = new vo8();
        io4 io4Var = vo8.b;
        w41 w41Var = vo8Var.a;
        w41Var.c(io4Var);
        w41Var.c(vo8.c);
        h = vo8Var.b();
        vo8 vo8Var2 = new vo8();
        vo8Var2.a.c(io4Var);
        i = vo8Var2.b();
    }

    public b37(qia qiaVar, wo8 wo8Var, bv5 bv5Var, bv5 bv5Var2, Bundle bundle) {
        this.a = qiaVar;
        this.b = wo8Var;
        this.c = bv5Var;
        this.d = bv5Var2;
        this.e = bundle;
    }
}
