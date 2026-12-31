package defpackage;

import android.os.Bundle;
import java.util.HashSet;
public final class j07 {
    public static final ada f;
    public static final ada g;
    public static final jl8 h;
    public static final jl8 i;
    public final ada a;
    public final jl8 b;
    public final vr5 c;
    public final vr5 d;
    public final Bundle e;

    static {
        int i2;
        HashSet hashSet = new HashSet();
        wd9 wd9Var = zca.d;
        int i3 = 0;
        while (true) {
            int i4 = wd9Var.d;
            i2 = wd9Var.d;
            if (i3 >= i4) {
                break;
            }
            hashSet.add(new zca(((Integer) wd9Var.get(i3)).intValue()));
            i3++;
        }
        wd9 wd9Var2 = zca.e;
        for (int i5 = 0; i5 < wd9Var2.d; i5++) {
            hashSet.add(new zca(((Integer) wd9Var2.get(i5)).intValue()));
        }
        f = new ada(hashSet);
        HashSet hashSet2 = new HashSet();
        for (int i6 = 0; i6 < i2; i6++) {
            hashSet2.add(new zca(((Integer) wd9Var.get(i6)).intValue()));
        }
        g = new ada(hashSet2);
        p45 p45Var = new p45((byte) 1);
        wd9 wd9Var3 = zca.f;
        p45Var.a(wd9Var3);
        p45Var.a(zca.g);
        p45Var.a(zca.d);
        p45Var.a(zca.e);
        new ada(p45Var.a);
        HashSet hashSet3 = new HashSet();
        for (int i7 = 0; i7 < wd9Var3.d; i7++) {
            hashSet3.add(new zca(((Integer) wd9Var3.get(i7)).intValue()));
        }
        for (int i8 = 0; i8 < i2; i8++) {
            hashSet3.add(new zca(((Integer) wd9Var.get(i8)).intValue()));
        }
        new ada(hashSet3);
        il8 il8Var = new il8();
        rm4 rm4Var = il8.b;
        t41 t41Var = il8Var.a;
        t41Var.e(rm4Var);
        t41Var.e(il8.c);
        h = il8Var.b();
        il8 il8Var2 = new il8();
        il8Var2.a.e(rm4Var);
        i = il8Var2.b();
    }

    public j07(ada adaVar, jl8 jl8Var, vr5 vr5Var, vr5 vr5Var2, Bundle bundle) {
        this.a = adaVar;
        this.b = jl8Var;
        this.c = vr5Var;
        this.d = vr5Var2;
        this.e = bundle;
    }
}
