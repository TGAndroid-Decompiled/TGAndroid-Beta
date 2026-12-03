package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public final class h77 extends ys2 {
    public static final dx6 s;
    public final qh0[] k;
    public final ArrayList l;
    public final wxb[] m;
    public final ArrayList n;
    public final xk7 o;
    public int p;
    public long[][] q;
    public om2 r;

    static {
        qw6 qw6Var = new qw6();
        qw6Var.a = "MergingMediaSource";
        s = qw6Var.a();
    }

    public h77(qh0... qh0VarArr) {
        xk7 xk7Var = new xk7((byte) 17);
        this.k = qh0VarArr;
        this.o = xk7Var;
        this.n = new ArrayList(Arrays.asList(qh0VarArr));
        this.p = -1;
        this.l = new ArrayList(qh0VarArr.length);
        for (int i = 0; i < qh0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new wxb[qh0VarArr.length];
        this.q = new long[0];
        e3e.b(8, "expectedKeys");
        e3e.b(2, "expectedValuesPerKey");
        cr2 c = cr2.c(8);
        ?? obj = new Object();
        e3e.b(2, "expectedValuesPerKey");
        new hn7(c).h = obj;
    }

    @Override
    public final boolean a(dx6 dx6Var) {
        qh0[] qh0VarArr = this.k;
        if (qh0VarArr.length <= 0 || !qh0VarArr[0].a(dx6Var)) {
            return false;
        }
        return true;
    }

    @Override
    public final vx6 c(t37 t37Var, p17 p17Var, long j) {
        qh0[] qh0VarArr = this.k;
        int length = qh0VarArr.length;
        vx6[] vx6VarArr = new vx6[length];
        wxb[] wxbVarArr = this.m;
        int b = wxbVarArr[0].b(t37Var.a);
        for (int i = 0; i < length; i++) {
            t37 a = t37Var.a(wxbVarArr[i].l(b));
            vx6VarArr[i] = qh0VarArr[i].c(a, p17Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new g77(a, vx6VarArr[i]));
        }
        return new f77(this.o, this.q[b], vx6VarArr);
    }

    @Override
    public final dx6 i() {
        qh0[] qh0VarArr = this.k;
        if (qh0VarArr.length > 0) {
            return qh0VarArr[0].i();
        }
        return s;
    }

    @Override
    public final void k() {
        om2 om2Var = this.r;
        if (om2Var == null) {
            super.k();
            return;
        }
        throw om2Var;
    }

    @Override
    public final void m(t8c t8cVar) {
        this.j = hic.q(null);
        int i = 0;
        while (true) {
            qh0[] qh0VarArr = this.k;
            if (i < qh0VarArr.length) {
                y(Integer.valueOf(i), qh0VarArr[i]);
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void o(vx6 vx6Var) {
        vx6 vx6Var2;
        vx6 vx6Var3;
        f77 f77Var = (f77) vx6Var;
        int i = 0;
        while (true) {
            qh0[] qh0VarArr = this.k;
            if (i < qh0VarArr.length) {
                List list = (List) this.l.get(i);
                boolean[] zArr = f77Var.b;
                vx6[] vx6VarArr = f77Var.a;
                if (zArr[i]) {
                    vx6Var2 = ((nxb) vx6VarArr[i]).a;
                } else {
                    vx6Var2 = vx6VarArr[i];
                }
                int i2 = 0;
                while (true) {
                    if (i2 >= list.size()) {
                        break;
                    } else if (((g77) list.get(i2)).b.equals(vx6Var2)) {
                        list.remove(i2);
                        break;
                    } else {
                        i2++;
                    }
                }
                qh0 qh0Var = qh0VarArr[i];
                if (f77Var.b[i]) {
                    vx6Var3 = ((nxb) vx6VarArr[i]).a;
                } else {
                    vx6Var3 = vx6VarArr[i];
                }
                qh0Var.o(vx6Var3);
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
    public final void t(dx6 dx6Var) {
        this.k[0].t(dx6Var);
    }

    @Override
    public final t37 u(Integer num, t37 t37Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((g77) list.get(i)).a.equals(t37Var)) {
                return ((g77) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override
    public final void x(Integer num, qh0 qh0Var, wxb wxbVar) {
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
            arrayList.remove(qh0Var);
            wxbVarArr[num.intValue()] = wxbVar;
            if (arrayList.isEmpty()) {
                n(wxbVarArr[0]);
            }
        }
    }
}
