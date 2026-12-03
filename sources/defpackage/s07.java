package defpackage;

import android.os.Bundle;
import java.util.HashSet;
public final class s07 {
    public static final vea f;
    public static final vea g;
    public static final fl8 h;
    public static final fl8 i;
    public final vea a;
    public final fl8 b;
    public final ks5 c;
    public final ks5 d;
    public final Bundle e;

    static {
        int i2;
        HashSet hashSet = new HashSet();
        te9 te9Var = uea.d;
        int i3 = 0;
        while (true) {
            int i4 = te9Var.d;
            i2 = te9Var.d;
            if (i3 >= i4) {
                break;
            }
            hashSet.add(new uea(((Integer) te9Var.get(i3)).intValue()));
            i3++;
        }
        te9 te9Var2 = uea.e;
        for (int i5 = 0; i5 < te9Var2.d; i5++) {
            hashSet.add(new uea(((Integer) te9Var2.get(i5)).intValue()));
        }
        f = new vea(hashSet);
        HashSet hashSet2 = new HashSet();
        for (int i6 = 0; i6 < i2; i6++) {
            hashSet2.add(new uea(((Integer) te9Var.get(i6)).intValue()));
        }
        g = new vea(hashSet2);
        h35 h35Var = new h35((byte) 1);
        te9 te9Var3 = uea.f;
        h35Var.a(te9Var3);
        h35Var.a(uea.g);
        h35Var.a(uea.d);
        h35Var.a(uea.e);
        new vea(h35Var.a);
        HashSet hashSet3 = new HashSet();
        for (int i7 = 0; i7 < te9Var3.d; i7++) {
            hashSet3.add(new uea(((Integer) te9Var3.get(i7)).intValue()));
        }
        for (int i8 = 0; i8 < i2; i8++) {
            hashSet3.add(new uea(((Integer) te9Var.get(i8)).intValue()));
        }
        new vea(hashSet3);
        el8 el8Var = new el8();
        dn4 dn4Var = el8.b;
        m41 m41Var = el8Var.a;
        m41Var.c(dn4Var);
        m41Var.c(el8.c);
        h = el8Var.b();
        el8 el8Var2 = new el8();
        el8Var2.a.c(dn4Var);
        i = el8Var2.b();
    }

    public s07(vea veaVar, fl8 fl8Var, ks5 ks5Var, ks5 ks5Var2, Bundle bundle) {
        this.a = veaVar;
        this.b = fl8Var;
        this.c = ks5Var;
        this.d = ks5Var2;
        this.e = bundle;
    }
}
