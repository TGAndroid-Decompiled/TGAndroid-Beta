package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public final class o57 extends mr2 {
    public static final lv6 s;
    public final rg0[] k;
    public final ArrayList l;
    public final xvb[] m;
    public final ArrayList n;
    public final cj7 o;
    public int p;
    public long[][] q;
    public gl2 r;

    static {
        yu6 yu6Var = new yu6();
        yu6Var.a = "MergingMediaSource";
        s = yu6Var.a();
    }

    public o57(rg0... rg0VarArr) {
        cj7 cj7Var = new cj7((byte) 17);
        this.k = rg0VarArr;
        this.o = cj7Var;
        this.n = new ArrayList(Arrays.asList(rg0VarArr));
        this.p = -1;
        this.l = new ArrayList(rg0VarArr.length);
        for (int i = 0; i < rg0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new xvb[rg0VarArr.length];
        this.q = new long[0];
        x0e.b(8, "expectedKeys");
        x0e.b(2, "expectedValuesPerKey");
        vp2 c = vp2.c(8);
        ?? obj = new Object();
        x0e.b(2, "expectedValuesPerKey");
        new rl7(c).h = obj;
    }

    @Override
    public final boolean a(lv6 lv6Var) {
        rg0[] rg0VarArr = this.k;
        if (rg0VarArr.length <= 0 || !rg0VarArr[0].a(lv6Var)) {
            return false;
        }
        return true;
    }

    @Override
    public final ew6 c(a27 a27Var, wz6 wz6Var, long j) {
        rg0[] rg0VarArr = this.k;
        int length = rg0VarArr.length;
        ew6[] ew6VarArr = new ew6[length];
        xvb[] xvbVarArr = this.m;
        int b = xvbVarArr[0].b(a27Var.a);
        for (int i = 0; i < length; i++) {
            a27 a = a27Var.a(xvbVarArr[i].l(b));
            ew6VarArr[i] = rg0VarArr[i].c(a, wz6Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new n57(a, ew6VarArr[i]));
        }
        return new m57(this.o, this.q[b], ew6VarArr);
    }

    @Override
    public final lv6 i() {
        rg0[] rg0VarArr = this.k;
        if (rg0VarArr.length > 0) {
            return rg0VarArr[0].i();
        }
        return s;
    }

    @Override
    public final void k() {
        gl2 gl2Var = this.r;
        if (gl2Var == null) {
            super.k();
            return;
        }
        throw gl2Var;
    }

    @Override
    public final void m(t6c t6cVar) {
        this.j = egc.q(null);
        int i = 0;
        while (true) {
            rg0[] rg0VarArr = this.k;
            if (i < rg0VarArr.length) {
                y(Integer.valueOf(i), rg0VarArr[i]);
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void o(ew6 ew6Var) {
        ew6 ew6Var2;
        ew6 ew6Var3;
        m57 m57Var = (m57) ew6Var;
        int i = 0;
        while (true) {
            rg0[] rg0VarArr = this.k;
            if (i < rg0VarArr.length) {
                List list = (List) this.l.get(i);
                boolean[] zArr = m57Var.b;
                ew6[] ew6VarArr = m57Var.a;
                if (zArr[i]) {
                    ew6Var2 = ((ovb) ew6VarArr[i]).a;
                } else {
                    ew6Var2 = ew6VarArr[i];
                }
                int i2 = 0;
                while (true) {
                    if (i2 >= list.size()) {
                        break;
                    } else if (((n57) list.get(i2)).b.equals(ew6Var2)) {
                        list.remove(i2);
                        break;
                    } else {
                        i2++;
                    }
                }
                rg0 rg0Var = rg0VarArr[i];
                if (m57Var.b[i]) {
                    ew6Var3 = ((ovb) ew6VarArr[i]).a;
                } else {
                    ew6Var3 = ew6VarArr[i];
                }
                rg0Var.o(ew6Var3);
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
    public final void t(lv6 lv6Var) {
        this.k[0].t(lv6Var);
    }

    @Override
    public final a27 u(Integer num, a27 a27Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((n57) list.get(i)).a.equals(a27Var)) {
                return ((n57) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override
    public final void x(Integer num, rg0 rg0Var, xvb xvbVar) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = xvbVar.h();
                this.p = i;
            } else {
                int h = xvbVar.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new IOException();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            xvb[] xvbVarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance(Long.TYPE, i, xvbVarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(rg0Var);
            xvbVarArr[num.intValue()] = xvbVar;
            if (arrayList.isEmpty()) {
                n(xvbVarArr[0]);
            }
        }
    }
}
