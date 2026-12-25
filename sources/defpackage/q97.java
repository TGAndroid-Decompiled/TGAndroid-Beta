package defpackage;

import android.os.Bundle;
import java.util.HashSet;
public final class q97 {
    public static final era f;
    public static final era g;
    public static final aw8 h;
    public static final aw8 i;
    public final era a;
    public final aw8 b;
    public final x06 c;
    public final x06 d;
    public final Bundle e;

    static {
        int i2;
        HashSet hashSet = new HashSet();
        zp9 zp9Var = dra.d;
        int i3 = 0;
        while (true) {
            int i4 = zp9Var.d;
            i2 = zp9Var.d;
            if (i3 >= i4) {
                break;
            }
            hashSet.add(new dra(((Integer) zp9Var.get(i3)).intValue()));
            i3++;
        }
        zp9 zp9Var2 = dra.e;
        for (int i5 = 0; i5 < zp9Var2.d; i5++) {
            hashSet.add(new dra(((Integer) zp9Var2.get(i5)).intValue()));
        }
        f = new era(hashSet);
        HashSet hashSet2 = new HashSet();
        for (int i6 = 0; i6 < i2; i6++) {
            hashSet2.add(new dra(((Integer) zp9Var.get(i6)).intValue()));
        }
        g = new era(hashSet2);
        ef9 ef9Var = new ef9((byte) 12);
        zp9 zp9Var3 = dra.f;
        ef9Var.b0(zp9Var3);
        ef9Var.b0(dra.g);
        ef9Var.b0(dra.d);
        ef9Var.b0(dra.e);
        new era((HashSet) ef9Var.b);
        HashSet hashSet3 = new HashSet();
        for (int i7 = 0; i7 < zp9Var3.d; i7++) {
            hashSet3.add(new dra(((Integer) zp9Var3.get(i7)).intValue()));
        }
        for (int i8 = 0; i8 < i2; i8++) {
            hashSet3.add(new dra(((Integer) zp9Var.get(i8)).intValue()));
        }
        new era(hashSet3);
        zv8 zv8Var = new zv8();
        ft4 ft4Var = zv8.b;
        l61 l61Var = zv8Var.a;
        l61Var.c(ft4Var);
        l61Var.c(zv8.c);
        h = zv8Var.b();
        zv8 zv8Var2 = new zv8();
        zv8Var2.a.c(ft4Var);
        i = zv8Var2.b();
    }

    public q97(era eraVar, aw8 aw8Var, x06 x06Var, x06 x06Var2, Bundle bundle) {
        this.a = eraVar;
        this.b = aw8Var;
        this.c = x06Var;
        this.d = x06Var2;
        this.e = bundle;
    }
}
