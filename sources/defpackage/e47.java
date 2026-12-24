package defpackage;

import android.os.Bundle;
import java.util.HashSet;
public final class e47 {
    public static final mka f;
    public static final mka g;
    public static final mq8 h;
    public static final mq8 i;
    public final mka a;
    public final mq8 b;
    public final lv5 c;
    public final lv5 d;
    public final Bundle e;

    static {
        int i2;
        HashSet hashSet = new HashSet();
        gk9 gk9Var = lka.d;
        int i3 = 0;
        while (true) {
            int i4 = gk9Var.d;
            i2 = gk9Var.d;
            if (i3 >= i4) {
                break;
            }
            hashSet.add(new lka(((Integer) gk9Var.get(i3)).intValue()));
            i3++;
        }
        gk9 gk9Var2 = lka.e;
        for (int i5 = 0; i5 < gk9Var2.d; i5++) {
            hashSet.add(new lka(((Integer) gk9Var2.get(i5)).intValue()));
        }
        f = new mka(hashSet);
        HashSet hashSet2 = new HashSet();
        for (int i6 = 0; i6 < i2; i6++) {
            hashSet2.add(new lka(((Integer) gk9Var.get(i6)).intValue()));
        }
        g = new mka(hashSet2);
        wh8 wh8Var = new wh8((byte) 16);
        gk9 gk9Var3 = lka.f;
        wh8Var.k0(gk9Var3);
        wh8Var.k0(lka.g);
        wh8Var.k0(lka.d);
        wh8Var.k0(lka.e);
        new mka((HashSet) wh8Var.b);
        HashSet hashSet3 = new HashSet();
        for (int i7 = 0; i7 < gk9Var3.d; i7++) {
            hashSet3.add(new lka(((Integer) gk9Var3.get(i7)).intValue()));
        }
        for (int i8 = 0; i8 < i2; i8++) {
            hashSet3.add(new lka(((Integer) gk9Var.get(i8)).intValue()));
        }
        new mka(hashSet3);
        lq8 lq8Var = new lq8();
        go4 go4Var = lq8.b;
        t41 t41Var = lq8Var.a;
        t41Var.c(go4Var);
        t41Var.c(lq8.c);
        h = lq8Var.b();
        lq8 lq8Var2 = new lq8();
        lq8Var2.a.c(go4Var);
        i = lq8Var2.b();
    }

    public e47(mka mkaVar, mq8 mq8Var, lv5 lv5Var, lv5 lv5Var2, Bundle bundle) {
        this.a = mkaVar;
        this.b = mq8Var;
        this.c = lv5Var;
        this.d = lv5Var2;
        this.e = bundle;
    }
}
