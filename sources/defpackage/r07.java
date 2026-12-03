package defpackage;

import android.os.Bundle;
import java.util.HashSet;
public final class r07 {
    public static final uea f;
    public static final uea g;
    public static final el8 h;
    public static final el8 i;
    public final uea a;
    public final el8 b;
    public final is5 c;
    public final is5 d;
    public final Bundle e;

    static {
        int i2;
        HashSet hashSet = new HashSet();
        se9 se9Var = tea.d;
        int i3 = 0;
        while (true) {
            int i4 = se9Var.d;
            i2 = se9Var.d;
            if (i3 >= i4) {
                break;
            }
            hashSet.add(new tea(((Integer) se9Var.get(i3)).intValue()));
            i3++;
        }
        se9 se9Var2 = tea.e;
        for (int i5 = 0; i5 < se9Var2.d; i5++) {
            hashSet.add(new tea(((Integer) se9Var2.get(i5)).intValue()));
        }
        f = new uea(hashSet);
        HashSet hashSet2 = new HashSet();
        for (int i6 = 0; i6 < i2; i6++) {
            hashSet2.add(new tea(((Integer) se9Var.get(i6)).intValue()));
        }
        g = new uea(hashSet2);
        f35 f35Var = new f35((byte) 1);
        se9 se9Var3 = tea.f;
        f35Var.a(se9Var3);
        f35Var.a(tea.g);
        f35Var.a(tea.d);
        f35Var.a(tea.e);
        new uea(f35Var.a);
        HashSet hashSet3 = new HashSet();
        for (int i7 = 0; i7 < se9Var3.d; i7++) {
            hashSet3.add(new tea(((Integer) se9Var3.get(i7)).intValue()));
        }
        for (int i8 = 0; i8 < i2; i8++) {
            hashSet3.add(new tea(((Integer) se9Var.get(i8)).intValue()));
        }
        new uea(hashSet3);
        dl8 dl8Var = new dl8();
        cn4 cn4Var = dl8.b;
        l41 l41Var = dl8Var.a;
        l41Var.c(cn4Var);
        l41Var.c(dl8.c);
        h = dl8Var.b();
        dl8 dl8Var2 = new dl8();
        dl8Var2.a.c(cn4Var);
        i = dl8Var2.b();
    }

    public r07(uea ueaVar, el8 el8Var, is5 is5Var, is5 is5Var2, Bundle bundle) {
        this.a = ueaVar;
        this.b = el8Var;
        this.c = is5Var;
        this.d = is5Var2;
        this.e = bundle;
    }
}
