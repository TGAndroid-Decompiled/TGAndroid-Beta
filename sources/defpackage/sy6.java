package defpackage;

import android.os.Bundle;
import java.util.HashSet;
public final class sy6 {
    public static final bca f;
    public static final bca g;
    public static final ki8 h;
    public static final ki8 i;
    public final bca a;
    public final ki8 b;
    public final kq5 c;
    public final kq5 d;
    public final Bundle e;

    static {
        int i2;
        HashSet hashSet = new HashSet();
        bc9 bc9Var = aca.d;
        int i3 = 0;
        while (true) {
            int i4 = bc9Var.d;
            i2 = bc9Var.d;
            if (i3 >= i4) {
                break;
            }
            hashSet.add(new aca(((Integer) bc9Var.get(i3)).intValue()));
            i3++;
        }
        bc9 bc9Var2 = aca.e;
        for (int i5 = 0; i5 < bc9Var2.d; i5++) {
            hashSet.add(new aca(((Integer) bc9Var2.get(i5)).intValue()));
        }
        f = new bca(hashSet);
        HashSet hashSet2 = new HashSet();
        for (int i6 = 0; i6 < i2; i6++) {
            hashSet2.add(new aca(((Integer) bc9Var.get(i6)).intValue()));
        }
        g = new bca(hashSet2);
        ha9 ha9Var = new ha9((byte) 9);
        bc9 bc9Var3 = aca.f;
        ha9Var.g(bc9Var3);
        ha9Var.g(aca.g);
        ha9Var.g(aca.d);
        ha9Var.g(aca.e);
        new bca((HashSet) ha9Var.b);
        HashSet hashSet3 = new HashSet();
        for (int i7 = 0; i7 < bc9Var3.d; i7++) {
            hashSet3.add(new aca(((Integer) bc9Var3.get(i7)).intValue()));
        }
        for (int i8 = 0; i8 < i2; i8++) {
            hashSet3.add(new aca(((Integer) bc9Var.get(i8)).intValue()));
        }
        new bca(hashSet3);
        ji8 ji8Var = new ji8();
        pl4 pl4Var = ji8.b;
        n41 n41Var = ji8Var.a;
        n41Var.c(pl4Var);
        n41Var.c(ji8.c);
        h = ji8Var.b();
        ji8 ji8Var2 = new ji8();
        ji8Var2.a.c(pl4Var);
        i = ji8Var2.b();
    }

    public sy6(bca bcaVar, ki8 ki8Var, kq5 kq5Var, kq5 kq5Var2, Bundle bundle) {
        this.a = bcaVar;
        this.b = ki8Var;
        this.c = kq5Var;
        this.d = kq5Var2;
        this.e = bundle;
    }
}
