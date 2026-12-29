package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public final class sa7 extends et2 {
    public static final u07 s;
    public final ri0[] k;
    public final ArrayList l;
    public final dqe[] m;
    public final ArrayList n;
    public final lo7 o;
    public int p;
    public long[][] q;
    public rm2 r;

    static {
        h07 h07Var = new h07();
        h07Var.b = "MergingMediaSource";
        s = h07Var.a();
    }

    public sa7(ri0... ri0VarArr) {
        ?? obj = new Object();
        this.k = ri0VarArr;
        this.o = obj;
        this.n = new ArrayList(Arrays.asList(ri0VarArr));
        this.p = -1;
        this.l = new ArrayList(ri0VarArr.length);
        for (int i = 0; i < ri0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new dqe[ri0VarArr.length];
        this.q = new long[0];
        seh.b(8, "expectedKeys");
        seh.b(2, "expectedValuesPerKey");
        ir2 c = ir2.c(8);
        ?? obj2 = new Object();
        seh.b(2, "expectedValuesPerKey");
        new z2(c).h = obj2;
    }

    @Override
    public final boolean a(u07 u07Var) {
        ri0[] ri0VarArr = this.k;
        if (ri0VarArr.length <= 0 || !ri0VarArr[0].a(u07Var)) {
            return false;
        }
        return true;
    }

    @Override
    public final m17 c(h77 h77Var, cl2 cl2Var, long j) {
        ri0[] ri0VarArr = this.k;
        int length = ri0VarArr.length;
        m17[] m17VarArr = new m17[length];
        dqe[] dqeVarArr = this.m;
        int b = dqeVarArr[0].b(h77Var.a);
        for (int i = 0; i < length; i++) {
            h77 a = h77Var.a(dqeVarArr[i].l(b));
            m17VarArr[i] = ri0VarArr[i].c(a, cl2Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new ra7(a, m17VarArr[i]));
        }
        return new qa7(this.o, this.q[b], m17VarArr);
    }

    @Override
    public final u07 i() {
        ri0[] ri0VarArr = this.k;
        if (ri0VarArr.length > 0) {
            return ri0VarArr[0].i();
        }
        return s;
    }

    @Override
    public final void k() {
        rm2 rm2Var = this.r;
        if (rm2Var == null) {
            super.k();
            return;
        }
        throw rm2Var;
    }

    @Override
    public final void m(b1f b1fVar) {
        this.j = lbf.r(null);
        int i = 0;
        while (true) {
            ri0[] ri0VarArr = this.k;
            if (i < ri0VarArr.length) {
                y(Integer.valueOf(i), ri0VarArr[i]);
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void o(m17 m17Var) {
        m17 m17Var2;
        m17 m17Var3;
        qa7 qa7Var = (qa7) m17Var;
        int i = 0;
        while (true) {
            ri0[] ri0VarArr = this.k;
            if (i < ri0VarArr.length) {
                List list = (List) this.l.get(i);
                boolean[] zArr = qa7Var.b;
                m17[] m17VarArr = qa7Var.a;
                if (zArr[i]) {
                    m17Var2 = ((tpe) m17VarArr[i]).a;
                } else {
                    m17Var2 = m17VarArr[i];
                }
                int i2 = 0;
                while (true) {
                    if (i2 >= list.size()) {
                        break;
                    } else if (((ra7) list.get(i2)).b.equals(m17Var2)) {
                        list.remove(i2);
                        break;
                    } else {
                        i2++;
                    }
                }
                ri0 ri0Var = ri0VarArr[i];
                if (qa7Var.b[i]) {
                    m17Var3 = ((tpe) m17VarArr[i]).a;
                } else {
                    m17Var3 = m17VarArr[i];
                }
                ri0Var.o(m17Var3);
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
    public final void t(u07 u07Var) {
        this.k[0].t(u07Var);
    }

    @Override
    public final h77 u(Integer num, h77 h77Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((ra7) list.get(i)).a.equals(h77Var)) {
                return ((ra7) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override
    public final void x(Integer num, ri0 ri0Var, dqe dqeVar) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = dqeVar.h();
                this.p = i;
            } else {
                int h = dqeVar.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new IOException();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            dqe[] dqeVarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance(Long.TYPE, i, dqeVarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(ri0Var);
            dqeVarArr[num.intValue()] = dqeVar;
            if (arrayList.isEmpty()) {
                n(dqeVarArr[0]);
            }
        }
    }
}
