package defpackage;

import android.os.Bundle;
import java.util.HashSet;
public final class fa7 {
    public static final esa f;
    public static final esa g;
    public static final ax8 h;
    public static final ax8 i;
    public final esa a;
    public final ax8 b;
    public final b16 c;
    public final b16 d;
    public final Bundle e;

    static {
        int i2;
        HashSet hashSet = new HashSet();
        zq9 zq9Var = dsa.d;
        int i3 = 0;
        while (true) {
            int i4 = zq9Var.d;
            i2 = zq9Var.d;
            if (i3 >= i4) {
                break;
            }
            hashSet.add(new dsa(((Integer) zq9Var.get(i3)).intValue()));
            i3++;
        }
        zq9 zq9Var2 = dsa.e;
        for (int i5 = 0; i5 < zq9Var2.d; i5++) {
            hashSet.add(new dsa(((Integer) zq9Var2.get(i5)).intValue()));
        }
        f = new esa(hashSet);
        HashSet hashSet2 = new HashSet();
        for (int i6 = 0; i6 < i2; i6++) {
            hashSet2.add(new dsa(((Integer) zq9Var.get(i6)).intValue()));
        }
        g = new esa(hashSet2);
        eg9 eg9Var = new eg9((byte) 12);
        zq9 zq9Var3 = dsa.f;
        eg9Var.b0(zq9Var3);
        eg9Var.b0(dsa.g);
        eg9Var.b0(dsa.d);
        eg9Var.b0(dsa.e);
        new esa((HashSet) eg9Var.b);
        HashSet hashSet3 = new HashSet();
        for (int i7 = 0; i7 < zq9Var3.d; i7++) {
            hashSet3.add(new dsa(((Integer) zq9Var3.get(i7)).intValue()));
        }
        for (int i8 = 0; i8 < i2; i8++) {
            hashSet3.add(new dsa(((Integer) zq9Var.get(i8)).intValue()));
        }
        new esa(hashSet3);
        zw8 zw8Var = new zw8();
        ht4 ht4Var = zw8.b;
        n61 n61Var = zw8Var.a;
        n61Var.c(ht4Var);
        n61Var.c(zw8.c);
        h = zw8Var.b();
        zw8 zw8Var2 = new zw8();
        zw8Var2.a.c(ht4Var);
        i = zw8Var2.b();
    }

    public fa7(esa esaVar, ax8 ax8Var, b16 b16Var, b16 b16Var2, Bundle bundle) {
        this.a = esaVar;
        this.b = ax8Var;
        this.c = b16Var;
        this.d = b16Var2;
        this.e = bundle;
    }
}
