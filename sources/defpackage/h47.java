package defpackage;

import android.os.Bundle;
import java.util.HashSet;
public final class h47 {
    public static final ija f;
    public static final ija g;
    public static final dq8 h;
    public static final dq8 i;
    public final ija a;
    public final dq8 b;
    public final fv5 c;
    public final fv5 d;
    public final Bundle e;

    static {
        int i2;
        HashSet hashSet = new HashSet();
        gj9 gj9Var = hja.d;
        int i3 = 0;
        while (true) {
            int i4 = gj9Var.d;
            i2 = gj9Var.d;
            if (i3 >= i4) {
                break;
            }
            hashSet.add(new hja(((Integer) gj9Var.get(i3)).intValue()));
            i3++;
        }
        gj9 gj9Var2 = hja.e;
        for (int i5 = 0; i5 < gj9Var2.d; i5++) {
            hashSet.add(new hja(((Integer) gj9Var2.get(i5)).intValue()));
        }
        f = new ija(hashSet);
        HashSet hashSet2 = new HashSet();
        for (int i6 = 0; i6 < i2; i6++) {
            hashSet2.add(new hja(((Integer) gj9Var.get(i6)).intValue()));
        }
        g = new ija(hashSet2);
        xa8 xa8Var = new xa8((byte) 22);
        gj9 gj9Var3 = hja.f;
        xa8Var.r(gj9Var3);
        xa8Var.r(hja.g);
        xa8Var.r(hja.d);
        xa8Var.r(hja.e);
        new ija((HashSet) xa8Var.b);
        HashSet hashSet3 = new HashSet();
        for (int i7 = 0; i7 < gj9Var3.d; i7++) {
            hashSet3.add(new hja(((Integer) gj9Var3.get(i7)).intValue()));
        }
        for (int i8 = 0; i8 < i2; i8++) {
            hashSet3.add(new hja(((Integer) gj9Var.get(i8)).intValue()));
        }
        new ija(hashSet3);
        cq8 cq8Var = new cq8();
        dp4 dp4Var = cq8.b;
        f51 f51Var = cq8Var.a;
        f51Var.e(dp4Var);
        f51Var.e(cq8.c);
        h = cq8Var.b();
        cq8 cq8Var2 = new cq8();
        cq8Var2.a.e(dp4Var);
        i = cq8Var2.b();
    }

    public h47(ija ijaVar, dq8 dq8Var, fv5 fv5Var, fv5 fv5Var2, Bundle bundle) {
        this.a = ijaVar;
        this.b = dq8Var;
        this.c = fv5Var;
        this.d = fv5Var2;
        this.e = bundle;
    }
}
