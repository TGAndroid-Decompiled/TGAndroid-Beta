package defpackage;

import java.util.ArrayList;
import java.util.IdentityHashMap;
public final class ip9 {
    public final fp9 a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final jp9 e;
    public int f;
    public int g;
    public jp9 h;

    public ip9(fp9 fp9Var, ArrayList arrayList, int i, int i2, jp9 jp9Var, int i3, int i4, jp9 jp9Var2) {
        this.a = fp9Var;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = jp9Var;
        this.f = i3;
        this.g = i4;
        this.h = jp9Var2;
    }

    public final urc a(int i) {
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
            return (urc) this.b.get(i);
        }
        return b(i).b(i2, i3);
    }

    public final jp9 b(int i) {
        if (i == this.c) {
            return this.e;
        }
        int i2 = this.f;
        ArrayList arrayList = this.b;
        fp9 fp9Var = this.a;
        if (i == i2) {
            jp9 jp9Var = this.h;
            if (jp9Var == null) {
                urc urcVar = (urc) arrayList.get(i);
                IdentityHashMap identityHashMap = new IdentityHashMap();
                jp9 jp9Var2 = new jp9(urcVar, identityHashMap, fp9Var.o(urcVar, 0, identityHashMap).length(), 0);
                this.h = jp9Var2;
                return jp9Var2;
            }
            return jp9Var;
        }
        urc urcVar2 = (urc) arrayList.get(i);
        IdentityHashMap identityHashMap2 = new IdentityHashMap();
        return new jp9(urcVar2, identityHashMap2, fp9Var.o(urcVar2, 0, identityHashMap2).length(), 0);
    }
}
