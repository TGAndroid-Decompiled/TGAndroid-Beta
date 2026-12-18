package defpackage;

import android.os.Bundle;
import java.util.HashSet;
public final class t87 {
    public static final nqa f;
    public static final nqa g;
    public static final nv8 h;
    public static final nv8 i;
    public final nqa a;
    public final nv8 b;
    public final uz5 c;
    public final uz5 d;
    public final Bundle e;

    static {
        int i2;
        HashSet hashSet = new HashSet();
        hp9 hp9Var = mqa.d;
        int i3 = 0;
        while (true) {
            int i4 = hp9Var.d;
            i2 = hp9Var.d;
            if (i3 >= i4) {
                break;
            }
            hashSet.add(new mqa(((Integer) hp9Var.get(i3)).intValue()));
            i3++;
        }
        hp9 hp9Var2 = mqa.e;
        for (int i5 = 0; i5 < hp9Var2.d; i5++) {
            hashSet.add(new mqa(((Integer) hp9Var2.get(i5)).intValue()));
        }
        f = new nqa(hashSet);
        HashSet hashSet2 = new HashSet();
        for (int i6 = 0; i6 < i2; i6++) {
            hashSet2.add(new mqa(((Integer) hp9Var.get(i6)).intValue()));
        }
        g = new nqa(hashSet2);
        kf8 kf8Var = new kf8((byte) 22);
        hp9 hp9Var3 = mqa.f;
        kf8Var.k(hp9Var3);
        kf8Var.k(mqa.g);
        kf8Var.k(mqa.d);
        kf8Var.k(mqa.e);
        new nqa((HashSet) kf8Var.b);
        HashSet hashSet3 = new HashSet();
        for (int i7 = 0; i7 < hp9Var3.d; i7++) {
            hashSet3.add(new mqa(((Integer) hp9Var3.get(i7)).intValue()));
        }
        for (int i8 = 0; i8 < i2; i8++) {
            hashSet3.add(new mqa(((Integer) hp9Var.get(i8)).intValue()));
        }
        new nqa(hashSet3);
        mv8 mv8Var = new mv8();
        bs4 bs4Var = mv8.b;
        n51 n51Var = mv8Var.a;
        n51Var.c(bs4Var);
        n51Var.c(mv8.c);
        h = mv8Var.b();
        mv8 mv8Var2 = new mv8();
        mv8Var2.a.c(bs4Var);
        i = mv8Var2.b();
    }

    public t87(nqa nqaVar, nv8 nv8Var, uz5 uz5Var, uz5 uz5Var2, Bundle bundle) {
        this.a = nqaVar;
        this.b = nv8Var;
        this.c = uz5Var;
        this.d = uz5Var2;
        this.e = bundle;
    }
}
