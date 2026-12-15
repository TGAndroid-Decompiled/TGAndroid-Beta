package defpackage;

import android.os.Bundle;
import java.util.HashSet;
public final class v27 {
    public static final kia f;
    public static final kia g;
    public static final qo8 h;
    public static final qo8 i;
    public final kia a;
    public final qo8 b;
    public final wu5 c;
    public final wu5 d;
    public final Bundle e;

    static {
        int i2;
        HashSet hashSet = new HashSet();
        fi9 fi9Var = jia.d;
        int i3 = 0;
        while (true) {
            int i4 = fi9Var.d;
            i2 = fi9Var.d;
            if (i3 >= i4) {
                break;
            }
            hashSet.add(new jia(((Integer) fi9Var.get(i3)).intValue()));
            i3++;
        }
        fi9 fi9Var2 = jia.e;
        for (int i5 = 0; i5 < fi9Var2.d; i5++) {
            hashSet.add(new jia(((Integer) fi9Var2.get(i5)).intValue()));
        }
        f = new kia(hashSet);
        HashSet hashSet2 = new HashSet();
        for (int i6 = 0; i6 < i2; i6++) {
            hashSet2.add(new jia(((Integer) fi9Var.get(i6)).intValue()));
        }
        g = new kia(hashSet2);
        p55 p55Var = new p55((byte) 1);
        fi9 fi9Var3 = jia.f;
        p55Var.a(fi9Var3);
        p55Var.a(jia.g);
        p55Var.a(jia.d);
        p55Var.a(jia.e);
        new kia(p55Var.a);
        HashSet hashSet3 = new HashSet();
        for (int i7 = 0; i7 < fi9Var3.d; i7++) {
            hashSet3.add(new jia(((Integer) fi9Var3.get(i7)).intValue()));
        }
        for (int i8 = 0; i8 < i2; i8++) {
            hashSet3.add(new jia(((Integer) fi9Var.get(i8)).intValue()));
        }
        new kia(hashSet3);
        po8 po8Var = new po8();
        fo4 fo4Var = po8.b;
        w41 w41Var = po8Var.a;
        w41Var.c(fo4Var);
        w41Var.c(po8.c);
        h = po8Var.b();
        po8 po8Var2 = new po8();
        po8Var2.a.c(fo4Var);
        i = po8Var2.b();
    }

    public v27(kia kiaVar, qo8 qo8Var, wu5 wu5Var, wu5 wu5Var2, Bundle bundle) {
        this.a = kiaVar;
        this.b = qo8Var;
        this.c = wu5Var;
        this.d = wu5Var2;
        this.e = bundle;
    }
}
