package defpackage;

import android.os.Bundle;
import java.util.HashSet;
public final class a37 {
    public static final oha f;
    public static final oha g;
    public static final lo8 h;
    public static final lo8 i;
    public final oha a;
    public final lo8 b;
    public final dv5 c;
    public final dv5 d;
    public final Bundle e;

    static {
        int i2;
        HashSet hashSet = new HashSet();
        oh9 oh9Var = nha.d;
        int i3 = 0;
        while (true) {
            int i4 = oh9Var.d;
            i2 = oh9Var.d;
            if (i3 >= i4) {
                break;
            }
            hashSet.add(new nha(((Integer) oh9Var.get(i3)).intValue()));
            i3++;
        }
        oh9 oh9Var2 = nha.e;
        for (int i5 = 0; i5 < oh9Var2.d; i5++) {
            hashSet.add(new nha(((Integer) oh9Var2.get(i5)).intValue()));
        }
        f = new oha(hashSet);
        HashSet hashSet2 = new HashSet();
        for (int i6 = 0; i6 < i2; i6++) {
            hashSet2.add(new nha(((Integer) oh9Var.get(i6)).intValue()));
        }
        g = new oha(hashSet2);
        f98 f98Var = new f98((byte) 22);
        oh9 oh9Var3 = nha.f;
        f98Var.r(oh9Var3);
        f98Var.r(nha.g);
        f98Var.r(nha.d);
        f98Var.r(nha.e);
        new oha((HashSet) f98Var.b);
        HashSet hashSet3 = new HashSet();
        for (int i7 = 0; i7 < oh9Var3.d; i7++) {
            hashSet3.add(new nha(((Integer) oh9Var3.get(i7)).intValue()));
        }
        for (int i8 = 0; i8 < i2; i8++) {
            hashSet3.add(new nha(((Integer) oh9Var.get(i8)).intValue()));
        }
        new oha(hashSet3);
        ko8 ko8Var = new ko8();
        cp4 cp4Var = ko8.b;
        e51 e51Var = ko8Var.a;
        e51Var.e(cp4Var);
        e51Var.e(ko8.c);
        h = ko8Var.b();
        ko8 ko8Var2 = new ko8();
        ko8Var2.a.e(cp4Var);
        i = ko8Var2.b();
    }

    public a37(oha ohaVar, lo8 lo8Var, dv5 dv5Var, dv5 dv5Var2, Bundle bundle) {
        this.a = ohaVar;
        this.b = lo8Var;
        this.c = dv5Var;
        this.d = dv5Var2;
        this.e = bundle;
    }
}
