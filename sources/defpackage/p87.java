package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public final class p87 extends gt2 {
    public static final my6 s;
    public final bi0[] k;
    public final ArrayList l;
    public final j0c[] m;
    public final ArrayList n;
    public final hm7 o;
    public int p;
    public long[][] q;
    public wm2 r;

    static {
        zx6 zx6Var = new zx6();
        zx6Var.a = "MergingMediaSource";
        s = zx6Var.a();
    }

    public p87(bi0... bi0VarArr) {
        hm7 hm7Var = new hm7((byte) 17);
        this.k = bi0VarArr;
        this.o = hm7Var;
        this.n = new ArrayList(Arrays.asList(bi0VarArr));
        this.p = -1;
        this.l = new ArrayList(bi0VarArr.length);
        for (int i = 0; i < bi0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new j0c[bi0VarArr.length];
        this.q = new long[0];
        l5e.b(8, "expectedKeys");
        l5e.b(2, "expectedValuesPerKey");
        kr2 c = kr2.c(8);
        ?? obj = new Object();
        l5e.b(2, "expectedValuesPerKey");
        new so7(c).h = obj;
    }

    @Override
    public final boolean a(my6 my6Var) {
        bi0[] bi0VarArr = this.k;
        if (bi0VarArr.length <= 0 || !bi0VarArr[0].a(my6Var)) {
            return false;
        }
        return true;
    }

    @Override
    public final ez6 c(b57 b57Var, x27 x27Var, long j) {
        bi0[] bi0VarArr = this.k;
        int length = bi0VarArr.length;
        ez6[] ez6VarArr = new ez6[length];
        j0c[] j0cVarArr = this.m;
        int b = j0cVarArr[0].b(b57Var.a);
        for (int i = 0; i < length; i++) {
            b57 a = b57Var.a(j0cVarArr[i].l(b));
            ez6VarArr[i] = bi0VarArr[i].c(a, x27Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new o87(a, ez6VarArr[i]));
        }
        return new n87(this.o, this.q[b], ez6VarArr);
    }

    @Override
    public final my6 i() {
        bi0[] bi0VarArr = this.k;
        if (bi0VarArr.length > 0) {
            return bi0VarArr[0].i();
        }
        return s;
    }

    @Override
    public final void k() {
        wm2 wm2Var = this.r;
        if (wm2Var == null) {
            super.k();
            return;
        }
        throw wm2Var;
    }

    @Override
    public final void m(bbc bbcVar) {
        this.j = nkc.q(null);
        int i = 0;
        while (true) {
            bi0[] bi0VarArr = this.k;
            if (i < bi0VarArr.length) {
                y(Integer.valueOf(i), bi0VarArr[i]);
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void o(ez6 ez6Var) {
        ez6 ez6Var2;
        ez6 ez6Var3;
        n87 n87Var = (n87) ez6Var;
        int i = 0;
        while (true) {
            bi0[] bi0VarArr = this.k;
            if (i < bi0VarArr.length) {
                List list = (List) this.l.get(i);
                boolean[] zArr = n87Var.b;
                ez6[] ez6VarArr = n87Var.a;
                if (zArr[i]) {
                    ez6Var2 = ((a0c) ez6VarArr[i]).a;
                } else {
                    ez6Var2 = ez6VarArr[i];
                }
                int i2 = 0;
                while (true) {
                    if (i2 >= list.size()) {
                        break;
                    } else if (((o87) list.get(i2)).b.equals(ez6Var2)) {
                        list.remove(i2);
                        break;
                    } else {
                        i2++;
                    }
                }
                bi0 bi0Var = bi0VarArr[i];
                if (n87Var.b[i]) {
                    ez6Var3 = ((a0c) ez6VarArr[i]).a;
                } else {
                    ez6Var3 = ez6VarArr[i];
                }
                bi0Var.o(ez6Var3);
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void q() {
        super.q();
        Arrays.fill(this.m, (Object) null);
        this.p = -1;
        this.r = null;
        ArrayList arrayList = this.n;
        arrayList.clear();
        Collections.addAll(arrayList, this.k);
    }

    @Override
    public final void t(my6 my6Var) {
        this.k[0].t(my6Var);
    }

    @Override
    public final b57 u(Integer num, b57 b57Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((o87) list.get(i)).a.equals(b57Var)) {
                return ((o87) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override
    public final void x(Integer num, bi0 bi0Var, j0c j0cVar) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = j0cVar.h();
                this.p = i;
            } else {
                int h = j0cVar.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new IOException();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            j0c[] j0cVarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance(Long.TYPE, i, j0cVarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(bi0Var);
            j0cVarArr[num.intValue()] = j0cVar;
            if (arrayList.isEmpty()) {
                n(j0cVarArr[0]);
            }
        }
    }
}
