package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public final class q97 extends st2 {
    public static final nz6 s;
    public final bi0[] k;
    public final ArrayList l;
    public final l2c[] m;
    public final ArrayList n;
    public final kn7 o;
    public int p;
    public long[][] q;
    public in2 r;

    static {
        az6 az6Var = new az6();
        az6Var.a = "MergingMediaSource";
        s = az6Var.a();
    }

    public q97(bi0... bi0VarArr) {
        kn7 kn7Var = new kn7((byte) 17);
        this.k = bi0VarArr;
        this.o = kn7Var;
        this.n = new ArrayList(Arrays.asList(bi0VarArr));
        this.p = -1;
        this.l = new ArrayList(bi0VarArr.length);
        for (int i = 0; i < bi0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new l2c[bi0VarArr.length];
        this.q = new long[0];
        w7e.b(8, "expectedKeys");
        w7e.b(2, "expectedValuesPerKey");
        wr2 c = wr2.c(8);
        ?? obj = new Object();
        w7e.b(2, "expectedValuesPerKey");
        new up7(c).h = obj;
    }

    @Override
    public final boolean a(nz6 nz6Var) {
        bi0[] bi0VarArr = this.k;
        if (bi0VarArr.length <= 0 || !bi0VarArr[0].a(nz6Var)) {
            return false;
        }
        return true;
    }

    @Override
    public final f07 c(c67 c67Var, y37 y37Var, long j) {
        bi0[] bi0VarArr = this.k;
        int length = bi0VarArr.length;
        f07[] f07VarArr = new f07[length];
        l2c[] l2cVarArr = this.m;
        int b = l2cVarArr[0].b(c67Var.a);
        for (int i = 0; i < length; i++) {
            c67 a = c67Var.a(l2cVarArr[i].l(b));
            f07VarArr[i] = bi0VarArr[i].c(a, y37Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new p97(a, f07VarArr[i]));
        }
        return new o97(this.o, this.q[b], f07VarArr);
    }

    @Override
    public final nz6 i() {
        bi0[] bi0VarArr = this.k;
        if (bi0VarArr.length > 0) {
            return bi0VarArr[0].i();
        }
        return s;
    }

    @Override
    public final void k() {
        in2 in2Var = this.r;
        if (in2Var == null) {
            super.k();
            return;
        }
        throw in2Var;
    }

    @Override
    public final void m(fdc fdcVar) {
        this.j = smc.q(null);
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
    public final void o(f07 f07Var) {
        f07 f07Var2;
        f07 f07Var3;
        o97 o97Var = (o97) f07Var;
        int i = 0;
        while (true) {
            bi0[] bi0VarArr = this.k;
            if (i < bi0VarArr.length) {
                List list = (List) this.l.get(i);
                boolean[] zArr = o97Var.b;
                f07[] f07VarArr = o97Var.a;
                if (zArr[i]) {
                    f07Var2 = ((c2c) f07VarArr[i]).a;
                } else {
                    f07Var2 = f07VarArr[i];
                }
                int i2 = 0;
                while (true) {
                    if (i2 >= list.size()) {
                        break;
                    } else if (((p97) list.get(i2)).b.equals(f07Var2)) {
                        list.remove(i2);
                        break;
                    } else {
                        i2++;
                    }
                }
                bi0 bi0Var = bi0VarArr[i];
                if (o97Var.b[i]) {
                    f07Var3 = ((c2c) f07VarArr[i]).a;
                } else {
                    f07Var3 = f07VarArr[i];
                }
                bi0Var.o(f07Var3);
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
    public final void t(nz6 nz6Var) {
        this.k[0].t(nz6Var);
    }

    @Override
    public final c67 u(Integer num, c67 c67Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((p97) list.get(i)).a.equals(c67Var)) {
                return ((p97) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override
    public final void x(Integer num, bi0 bi0Var, l2c l2cVar) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = l2cVar.h();
                this.p = i;
            } else {
                int h = l2cVar.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new IOException();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            l2c[] l2cVarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance(Long.TYPE, i, l2cVarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(bi0Var);
            l2cVarArr[num.intValue()] = l2cVar;
            if (arrayList.isEmpty()) {
                n(l2cVarArr[0]);
            }
        }
    }
}
