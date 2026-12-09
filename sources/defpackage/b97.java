package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public final class b97 extends ht2 {
    public static final yy6 s;
    public final ai0[] k;
    public final ArrayList l;
    public final o0c[] m;
    public final ArrayList n;
    public final um7 o;
    public int p;
    public long[][] q;
    public wm2 r;

    static {
        ly6 ly6Var = new ly6();
        ly6Var.a = "MergingMediaSource";
        s = ly6Var.a();
    }

    public b97(ai0... ai0VarArr) {
        um7 um7Var = new um7((byte) 17);
        this.k = ai0VarArr;
        this.o = um7Var;
        this.n = new ArrayList(Arrays.asList(ai0VarArr));
        this.p = -1;
        this.l = new ArrayList(ai0VarArr.length);
        for (int i = 0; i < ai0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new o0c[ai0VarArr.length];
        this.q = new long[0];
        s5e.b(8, "expectedKeys");
        s5e.b(2, "expectedValuesPerKey");
        lr2 c = lr2.c(8);
        ?? obj = new Object();
        s5e.b(2, "expectedValuesPerKey");
        new fp7(c).h = obj;
    }

    @Override
    public final boolean a(yy6 yy6Var) {
        ai0[] ai0VarArr = this.k;
        if (ai0VarArr.length <= 0 || !ai0VarArr[0].a(yy6Var)) {
            return false;
        }
        return true;
    }

    @Override
    public final qz6 c(n57 n57Var, j37 j37Var, long j) {
        ai0[] ai0VarArr = this.k;
        int length = ai0VarArr.length;
        qz6[] qz6VarArr = new qz6[length];
        o0c[] o0cVarArr = this.m;
        int b = o0cVarArr[0].b(n57Var.a);
        for (int i = 0; i < length; i++) {
            n57 a = n57Var.a(o0cVarArr[i].l(b));
            qz6VarArr[i] = ai0VarArr[i].c(a, j37Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new a97(a, qz6VarArr[i]));
        }
        return new z87(this.o, this.q[b], qz6VarArr);
    }

    @Override
    public final yy6 i() {
        ai0[] ai0VarArr = this.k;
        if (ai0VarArr.length > 0) {
            return ai0VarArr[0].i();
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
    public final void m(hbc hbcVar) {
        this.j = wkc.q(null);
        int i = 0;
        while (true) {
            ai0[] ai0VarArr = this.k;
            if (i < ai0VarArr.length) {
                y(Integer.valueOf(i), ai0VarArr[i]);
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void o(qz6 qz6Var) {
        qz6 qz6Var2;
        qz6 qz6Var3;
        z87 z87Var = (z87) qz6Var;
        int i = 0;
        while (true) {
            ai0[] ai0VarArr = this.k;
            if (i < ai0VarArr.length) {
                List list = (List) this.l.get(i);
                boolean[] zArr = z87Var.b;
                qz6[] qz6VarArr = z87Var.a;
                if (zArr[i]) {
                    qz6Var2 = ((f0c) qz6VarArr[i]).a;
                } else {
                    qz6Var2 = qz6VarArr[i];
                }
                int i2 = 0;
                while (true) {
                    if (i2 >= list.size()) {
                        break;
                    } else if (((a97) list.get(i2)).b.equals(qz6Var2)) {
                        list.remove(i2);
                        break;
                    } else {
                        i2++;
                    }
                }
                ai0 ai0Var = ai0VarArr[i];
                if (z87Var.b[i]) {
                    qz6Var3 = ((f0c) qz6VarArr[i]).a;
                } else {
                    qz6Var3 = qz6VarArr[i];
                }
                ai0Var.o(qz6Var3);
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
    public final void t(yy6 yy6Var) {
        this.k[0].t(yy6Var);
    }

    @Override
    public final n57 u(Integer num, n57 n57Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((a97) list.get(i)).a.equals(n57Var)) {
                return ((a97) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override
    public final void x(Integer num, ai0 ai0Var, o0c o0cVar) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = o0cVar.h();
                this.p = i;
            } else {
                int h = o0cVar.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new IOException();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            o0c[] o0cVarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance(Long.TYPE, i, o0cVarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(ai0Var);
            o0cVarArr[num.intValue()] = o0cVar;
            if (arrayList.isEmpty()) {
                n(o0cVarArr[0]);
            }
        }
    }
}
