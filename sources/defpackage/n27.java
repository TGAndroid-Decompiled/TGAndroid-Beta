package defpackage;

import android.os.Bundle;
import java.util.HashSet;
public final class n27 {
    public static final iha f;
    public static final iha g;
    public static final ao8 h;
    public static final ao8 i;
    public final iha a;
    public final ao8 b;
    public final cu5 c;
    public final cu5 d;
    public final Bundle e;

    static {
        int i2;
        HashSet hashSet = new HashSet();
        mh9 mh9Var = hha.d;
        int i3 = 0;
        while (true) {
            int i4 = mh9Var.d;
            i2 = mh9Var.d;
            if (i3 >= i4) {
                break;
            }
            hashSet.add(new hha(((Integer) mh9Var.get(i3)).intValue()));
            i3++;
        }
        mh9 mh9Var2 = hha.e;
        for (int i5 = 0; i5 < mh9Var2.d; i5++) {
            hashSet.add(new hha(((Integer) mh9Var2.get(i5)).intValue()));
        }
        f = new iha(hashSet);
        HashSet hashSet2 = new HashSet();
        for (int i6 = 0; i6 < i2; i6++) {
            hashSet2.add(new hha(((Integer) mh9Var.get(i6)).intValue()));
        }
        g = new iha(hashSet2);
        wl8 wl8Var = new wl8((byte) 16);
        mh9 mh9Var3 = hha.f;
        wl8Var.N(mh9Var3);
        wl8Var.N(hha.g);
        wl8Var.N(hha.d);
        wl8Var.N(hha.e);
        new iha((HashSet) wl8Var.b);
        HashSet hashSet3 = new HashSet();
        for (int i7 = 0; i7 < mh9Var3.d; i7++) {
            hashSet3.add(new hha(((Integer) mh9Var3.get(i7)).intValue()));
        }
        for (int i8 = 0; i8 < i2; i8++) {
            hashSet3.add(new hha(((Integer) mh9Var.get(i8)).intValue()));
        }
        new iha(hashSet3);
        zn8 zn8Var = new zn8();
        tn4 tn4Var = zn8.b;
        w41 w41Var = zn8Var.a;
        w41Var.e(tn4Var);
        w41Var.e(zn8.c);
        h = zn8Var.b();
        zn8 zn8Var2 = new zn8();
        zn8Var2.a.e(tn4Var);
        i = zn8Var2.b();
    }

    public n27(iha ihaVar, ao8 ao8Var, cu5 cu5Var, cu5 cu5Var2, Bundle bundle) {
        this.a = ihaVar;
        this.b = ao8Var;
        this.c = cu5Var;
        this.d = cu5Var2;
        this.e = bundle;
    }
}
