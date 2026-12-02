package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public final class g77 extends xs2 {
    public static final cx6 s;
    public final ph0[] k;
    public final ArrayList l;
    public final xxb[] m;
    public final ArrayList n;
    public final xk7 o;
    public int p;
    public long[][] q;
    public nm2 r;

    static {
        pw6 pw6Var = new pw6();
        pw6Var.a = "MergingMediaSource";
        s = pw6Var.a();
    }

    public g77(ph0... ph0VarArr) {
        xk7 xk7Var = new xk7((byte) 17);
        this.k = ph0VarArr;
        this.o = xk7Var;
        this.n = new ArrayList(Arrays.asList(ph0VarArr));
        this.p = -1;
        this.l = new ArrayList(ph0VarArr.length);
        for (int i = 0; i < ph0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new xxb[ph0VarArr.length];
        this.q = new long[0];
        f3e.b(8, "expectedKeys");
        f3e.b(2, "expectedValuesPerKey");
        br2 c = br2.c(8);
        ?? obj = new Object();
        f3e.b(2, "expectedValuesPerKey");
        new hn7(c).h = obj;
    }

    @Override
    public final boolean a(cx6 cx6Var) {
        ph0[] ph0VarArr = this.k;
        if (ph0VarArr.length <= 0 || !ph0VarArr[0].a(cx6Var)) {
            return false;
        }
        return true;
    }

    @Override
    public final ux6 c(s37 s37Var, o17 o17Var, long j) {
        ph0[] ph0VarArr = this.k;
        int length = ph0VarArr.length;
        ux6[] ux6VarArr = new ux6[length];
        xxb[] xxbVarArr = this.m;
        int b = xxbVarArr[0].b(s37Var.a);
        for (int i = 0; i < length; i++) {
            s37 a = s37Var.a(xxbVarArr[i].l(b));
            ux6VarArr[i] = ph0VarArr[i].c(a, o17Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new f77(a, ux6VarArr[i]));
        }
        return new e77(this.o, this.q[b], ux6VarArr);
    }

    @Override
    public final cx6 i() {
        ph0[] ph0VarArr = this.k;
        if (ph0VarArr.length > 0) {
            return ph0VarArr[0].i();
        }
        return s;
    }

    @Override
    public final void k() {
        nm2 nm2Var = this.r;
        if (nm2Var == null) {
            super.k();
            return;
        }
        throw nm2Var;
    }

    @Override
    public final void m(t8c t8cVar) {
        this.j = hic.q(null);
        int i = 0;
        while (true) {
            ph0[] ph0VarArr = this.k;
            if (i < ph0VarArr.length) {
                y(Integer.valueOf(i), ph0VarArr[i]);
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void o(ux6 ux6Var) {
        ux6 ux6Var2;
        ux6 ux6Var3;
        e77 e77Var = (e77) ux6Var;
        int i = 0;
        while (true) {
            ph0[] ph0VarArr = this.k;
            if (i < ph0VarArr.length) {
                List list = (List) this.l.get(i);
                boolean[] zArr = e77Var.b;
                ux6[] ux6VarArr = e77Var.a;
                if (zArr[i]) {
                    ux6Var2 = ((oxb) ux6VarArr[i]).a;
                } else {
                    ux6Var2 = ux6VarArr[i];
                }
                int i2 = 0;
                while (true) {
                    if (i2 >= list.size()) {
                        break;
                    } else if (((f77) list.get(i2)).b.equals(ux6Var2)) {
                        list.remove(i2);
                        break;
                    } else {
                        i2++;
                    }
                }
                ph0 ph0Var = ph0VarArr[i];
                if (e77Var.b[i]) {
                    ux6Var3 = ((oxb) ux6VarArr[i]).a;
                } else {
                    ux6Var3 = ux6VarArr[i];
                }
                ph0Var.o(ux6Var3);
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
    public final void t(cx6 cx6Var) {
        this.k[0].t(cx6Var);
    }

    @Override
    public final s37 u(Integer num, s37 s37Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((f77) list.get(i)).a.equals(s37Var)) {
                return ((f77) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override
    public final void x(Integer num, ph0 ph0Var, xxb xxbVar) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = xxbVar.h();
                this.p = i;
            } else {
                int h = xxbVar.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new IOException();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            xxb[] xxbVarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance(Long.TYPE, i, xxbVarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(ph0Var);
            xxbVarArr[num.intValue()] = xxbVar;
            if (arrayList.isEmpty()) {
                n(xxbVarArr[0]);
            }
        }
    }
}
