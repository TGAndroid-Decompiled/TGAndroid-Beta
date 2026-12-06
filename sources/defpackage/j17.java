package defpackage;

import android.os.Bundle;
import java.util.HashSet;
public final class j17 {
    public static final nga f;
    public static final nga g;
    public static final tm8 h;
    public static final tm8 i;
    public final nga a;
    public final tm8 b;
    public final ys5 c;
    public final ys5 d;
    public final Bundle e;

    static {
        int i2;
        HashSet hashSet = new HashSet();
        ig9 ig9Var = mga.d;
        int i3 = 0;
        while (true) {
            int i4 = ig9Var.d;
            i2 = ig9Var.d;
            if (i3 >= i4) {
                break;
            }
            hashSet.add(new mga(((Integer) ig9Var.get(i3)).intValue()));
            i3++;
        }
        ig9 ig9Var2 = mga.e;
        for (int i5 = 0; i5 < ig9Var2.d; i5++) {
            hashSet.add(new mga(((Integer) ig9Var2.get(i5)).intValue()));
        }
        f = new nga(hashSet);
        HashSet hashSet2 = new HashSet();
        for (int i6 = 0; i6 < i2; i6++) {
            hashSet2.add(new mga(((Integer) ig9Var.get(i6)).intValue()));
        }
        g = new nga(hashSet2);
        n59 n59Var = new n59((byte) 12);
        ig9 ig9Var3 = mga.f;
        n59Var.g(ig9Var3);
        n59Var.g(mga.g);
        n59Var.g(mga.d);
        n59Var.g(mga.e);
        new nga((HashSet) n59Var.b);
        HashSet hashSet3 = new HashSet();
        for (int i7 = 0; i7 < ig9Var3.d; i7++) {
            hashSet3.add(new mga(((Integer) ig9Var3.get(i7)).intValue()));
        }
        for (int i8 = 0; i8 < i2; i8++) {
            hashSet3.add(new mga(((Integer) ig9Var.get(i8)).intValue()));
        }
        new nga(hashSet3);
        sm8 sm8Var = new sm8();
        on4 on4Var = sm8.b;
        r41 r41Var = sm8Var.a;
        r41Var.c(on4Var);
        r41Var.c(sm8.c);
        h = sm8Var.b();
        sm8 sm8Var2 = new sm8();
        sm8Var2.a.c(on4Var);
        i = sm8Var2.b();
    }

    public j17(nga ngaVar, tm8 tm8Var, ys5 ys5Var, ys5 ys5Var2, Bundle bundle) {
        this.a = ngaVar;
        this.b = tm8Var;
        this.c = ys5Var;
        this.d = ys5Var2;
        this.e = bundle;
    }
}
