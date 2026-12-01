package defpackage;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.tgnet.tl.TL_iv;
public final class bq9 {
    public final zp9 a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final cq9 e;
    public int f;
    public int g;
    public cq9 h;

    public bq9(zp9 zp9Var, ArrayList arrayList, int i, int i2, cq9 cq9Var, int i3, int i4, cq9 cq9Var2) {
        this.a = zp9Var;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = cq9Var;
        this.f = i3;
        this.g = i4;
        this.h = cq9Var2;
    }

    public final TL_iv.RichText a(int i) {
        int i2;
        int i3;
        if (i == this.c) {
            i2 = this.d;
        } else {
            i2 = 0;
        }
        if (i == this.f) {
            i3 = this.g;
        } else {
            i3 = Integer.MAX_VALUE;
        }
        if (i2 == 0 && i3 == Integer.MAX_VALUE) {
            return (TL_iv.RichText) this.b.get(i);
        }
        return b(i).b(i2, i3);
    }

    public final cq9 b(int i) {
        if (i == this.c) {
            return this.e;
        }
        int i2 = this.f;
        ArrayList arrayList = this.b;
        zp9 zp9Var = this.a;
        if (i == i2) {
            cq9 cq9Var = this.h;
            if (cq9Var == null) {
                TL_iv.RichText richText = (TL_iv.RichText) arrayList.get(i);
                IdentityHashMap identityHashMap = new IdentityHashMap();
                cq9 cq9Var2 = new cq9(richText, identityHashMap, zp9Var.o(richText, 0, identityHashMap).length(), 0);
                this.h = cq9Var2;
                return cq9Var2;
            }
            return cq9Var;
        }
        TL_iv.RichText richText2 = (TL_iv.RichText) arrayList.get(i);
        IdentityHashMap identityHashMap2 = new IdentityHashMap();
        return new cq9(richText2, identityHashMap2, zp9Var.o(richText2, 0, identityHashMap2).length(), 0);
    }
}
