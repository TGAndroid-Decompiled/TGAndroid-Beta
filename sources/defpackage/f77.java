package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public final class f77 extends xs2 {
    public static final bx6 s;
    public final ph0[] k;
    public final ArrayList l;
    public final wxb[] m;
    public final ArrayList n;
    public final wk7 o;
    public int p;
    public long[][] q;
    public nm2 r;

    static {
        ow6 ow6Var = new ow6();
        ow6Var.a = "MergingMediaSource";
        s = ow6Var.a();
    }

    public f77(ph0... ph0VarArr) {
        wk7 wk7Var = new wk7((byte) 17);
        this.k = ph0VarArr;
        this.o = wk7Var;
        this.n = new ArrayList(Arrays.asList(ph0VarArr));
        this.p = -1;
        this.l = new ArrayList(ph0VarArr.length);
        for (int i = 0; i < ph0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new wxb[ph0VarArr.length];
        this.q = new long[0];
        e3e.b(8, "expectedKeys");
        e3e.b(2, "expectedValuesPerKey");
        br2 c = br2.c(8);
        ?? obj = new Object();
        e3e.b(2, "expectedValuesPerKey");
        new gn7(c).h = obj;
    }

    @Override
    public final boolean a(bx6 bx6Var) {
        ph0[] ph0VarArr = this.k;
        if (ph0VarArr.length <= 0 || !ph0VarArr[0].a(bx6Var)) {
            return false;
        }
        return true;
    }

    @Override
    public final tx6 c(r37 r37Var, n17 n17Var, long j) {
        ph0[] ph0VarArr = this.k;
        int length = ph0VarArr.length;
        tx6[] tx6VarArr = new tx6[length];
        wxb[] wxbVarArr = this.m;
        int b = wxbVarArr[0].b(r37Var.a);
        for (int i = 0; i < length; i++) {
            r37 a = r37Var.a(wxbVarArr[i].l(b));
            tx6VarArr[i] = ph0VarArr[i].c(a, n17Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new e77(a, tx6VarArr[i]));
        }
        return new d77(this.o, this.q[b], tx6VarArr);
    }

    @Override
    public final bx6 i() {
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
    public final void m(s8c s8cVar) {
        this.j = gic.q(null);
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
    public final void o(tx6 tx6Var) {
        tx6 tx6Var2;
        tx6 tx6Var3;
        d77 d77Var = (d77) tx6Var;
        int i = 0;
        while (true) {
            ph0[] ph0VarArr = this.k;
            if (i < ph0VarArr.length) {
                List list = (List) this.l.get(i);
                boolean[] zArr = d77Var.b;
                tx6[] tx6VarArr = d77Var.a;
                if (zArr[i]) {
                    tx6Var2 = ((nxb) tx6VarArr[i]).a;
                } else {
                    tx6Var2 = tx6VarArr[i];
                }
                int i2 = 0;
                while (true) {
                    if (i2 >= list.size()) {
                        break;
                    } else if (((e77) list.get(i2)).b.equals(tx6Var2)) {
                        list.remove(i2);
                        break;
                    } else {
                        i2++;
                    }
                }
                ph0 ph0Var = ph0VarArr[i];
                if (d77Var.b[i]) {
                    tx6Var3 = ((nxb) tx6VarArr[i]).a;
                } else {
                    tx6Var3 = tx6VarArr[i];
                }
                ph0Var.o(tx6Var3);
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
    public final void t(bx6 bx6Var) {
        this.k[0].t(bx6Var);
    }

    @Override
    public final r37 u(Integer num, r37 r37Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((e77) list.get(i)).a.equals(r37Var)) {
                return ((e77) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override
    public final void x(Integer num, ph0 ph0Var, wxb wxbVar) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = wxbVar.h();
                this.p = i;
            } else {
                int h = wxbVar.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new IOException();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            wxb[] wxbVarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance(Long.TYPE, i, wxbVarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(ph0Var);
            wxbVarArr[num.intValue()] = wxbVar;
            if (arrayList.isEmpty()) {
                n(wxbVarArr[0]);
            }
        }
    }
}
