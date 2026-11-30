package defpackage;

import android.os.Bundle;
import java.util.HashSet;
public final class az6 {
    public static final bda f;
    public static final bda g;
    public static final jj8 h;
    public static final jj8 i;
    public final bda a;
    public final jj8 b;
    public final sq5 c;
    public final sq5 d;
    public final Bundle e;

    static {
        int i2;
        HashSet hashSet = new HashSet();
        yc9 yc9Var = ada.d;
        int i3 = 0;
        while (true) {
            int i4 = yc9Var.d;
            i2 = yc9Var.d;
            if (i3 >= i4) {
                break;
            }
            hashSet.add(new ada(((Integer) yc9Var.get(i3)).intValue()));
            i3++;
        }
        yc9 yc9Var2 = ada.e;
        for (int i5 = 0; i5 < yc9Var2.d; i5++) {
            hashSet.add(new ada(((Integer) yc9Var2.get(i5)).intValue()));
        }
        f = new bda(hashSet);
        HashSet hashSet2 = new HashSet();
        for (int i6 = 0; i6 < i2; i6++) {
            hashSet2.add(new ada(((Integer) yc9Var.get(i6)).intValue()));
        }
        g = new bda(hashSet2);
        eb9 eb9Var = new eb9((byte) 9);
        yc9 yc9Var3 = ada.f;
        eb9Var.c(yc9Var3);
        eb9Var.c(ada.g);
        eb9Var.c(ada.d);
        eb9Var.c(ada.e);
        new bda((HashSet) eb9Var.b);
        HashSet hashSet3 = new HashSet();
        for (int i7 = 0; i7 < yc9Var3.d; i7++) {
            hashSet3.add(new ada(((Integer) yc9Var3.get(i7)).intValue()));
        }
        for (int i8 = 0; i8 < i2; i8++) {
            hashSet3.add(new ada(((Integer) yc9Var.get(i8)).intValue()));
        }
        new bda(hashSet3);
        ij8 ij8Var = new ij8();
        ml4 ml4Var = ij8.b;
        o31 o31Var = ij8Var.a;
        o31Var.c(ml4Var);
        o31Var.c(ij8.c);
        h = ij8Var.b();
        ij8 ij8Var2 = new ij8();
        ij8Var2.a.c(ml4Var);
        i = ij8Var2.b();
    }

    public az6(bda bdaVar, jj8 jj8Var, sq5 sq5Var, sq5 sq5Var2, Bundle bundle) {
        this.a = bdaVar;
        this.b = jj8Var;
        this.c = sq5Var;
        this.d = sq5Var2;
        this.e = bundle;
    }
}
