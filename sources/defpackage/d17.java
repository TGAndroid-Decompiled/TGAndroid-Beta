package defpackage;

import android.os.Bundle;
import java.util.HashSet;
public final class d17 {
    public static final cga f;
    public static final cga g;
    public static final mm8 h;
    public static final mm8 i;
    public final cga a;
    public final mm8 b;
    public final rs5 c;
    public final rs5 d;
    public final Bundle e;

    static {
        int i2;
        HashSet hashSet = new HashSet();
        yf9 yf9Var = bga.d;
        int i3 = 0;
        while (true) {
            int i4 = yf9Var.d;
            i2 = yf9Var.d;
            if (i3 >= i4) {
                break;
            }
            hashSet.add(new bga(((Integer) yf9Var.get(i3)).intValue()));
            i3++;
        }
        yf9 yf9Var2 = bga.e;
        for (int i5 = 0; i5 < yf9Var2.d; i5++) {
            hashSet.add(new bga(((Integer) yf9Var2.get(i5)).intValue()));
        }
        f = new cga(hashSet);
        HashSet hashSet2 = new HashSet();
        for (int i6 = 0; i6 < i2; i6++) {
            hashSet2.add(new bga(((Integer) yf9Var.get(i6)).intValue()));
        }
        g = new cga(hashSet2);
        e59 e59Var = new e59((byte) 12);
        yf9 yf9Var3 = bga.f;
        e59Var.i(yf9Var3);
        e59Var.i(bga.g);
        e59Var.i(bga.d);
        e59Var.i(bga.e);
        new cga((HashSet) e59Var.b);
        HashSet hashSet3 = new HashSet();
        for (int i7 = 0; i7 < yf9Var3.d; i7++) {
            hashSet3.add(new bga(((Integer) yf9Var3.get(i7)).intValue()));
        }
        for (int i8 = 0; i8 < i2; i8++) {
            hashSet3.add(new bga(((Integer) yf9Var.get(i8)).intValue()));
        }
        new cga(hashSet3);
        lm8 lm8Var = new lm8();
        nn4 nn4Var = lm8.b;
        m41 m41Var = lm8Var.a;
        m41Var.c(nn4Var);
        m41Var.c(lm8.c);
        h = lm8Var.b();
        lm8 lm8Var2 = new lm8();
        lm8Var2.a.c(nn4Var);
        i = lm8Var2.b();
    }

    public d17(cga cgaVar, mm8 mm8Var, rs5 rs5Var, rs5 rs5Var2, Bundle bundle) {
        this.a = cgaVar;
        this.b = mm8Var;
        this.c = rs5Var;
        this.d = rs5Var2;
        this.e = bundle;
    }
}
