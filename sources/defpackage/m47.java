package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public final class m47 extends lr2 {
    public static final ju6 s;
    public final rg0[] k;
    public final ArrayList l;
    public final qub[] m;
    public final ArrayList n;
    public final zh7 o;
    public int p;
    public long[][] q;
    public fl2 r;

    static {
        wt6 wt6Var = new wt6();
        wt6Var.a = "MergingMediaSource";
        s = wt6Var.a();
    }

    public m47(rg0... rg0VarArr) {
        zh7 zh7Var = new zh7((byte) 17);
        this.k = rg0VarArr;
        this.o = zh7Var;
        this.n = new ArrayList(Arrays.asList(rg0VarArr));
        this.p = -1;
        this.l = new ArrayList(rg0VarArr.length);
        for (int i = 0; i < rg0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new qub[rg0VarArr.length];
        this.q = new long[0];
        xyd.b(8, "expectedKeys");
        xyd.b(2, "expectedValuesPerKey");
        up2 c = up2.c(8);
        ?? obj = new Object();
        xyd.b(2, "expectedValuesPerKey");
        new pk7(c).h = obj;
    }

    @Override
    public final boolean a(ju6 ju6Var) {
        rg0[] rg0VarArr = this.k;
        if (rg0VarArr.length <= 0 || !rg0VarArr[0].a(ju6Var)) {
            return false;
        }
        return true;
    }

    @Override
    public final bv6 c(z07 z07Var, vy6 vy6Var, long j) {
        rg0[] rg0VarArr = this.k;
        int length = rg0VarArr.length;
        bv6[] bv6VarArr = new bv6[length];
        qub[] qubVarArr = this.m;
        int b = qubVarArr[0].b(z07Var.a);
        for (int i = 0; i < length; i++) {
            z07 a = z07Var.a(qubVarArr[i].l(b));
            bv6VarArr[i] = rg0VarArr[i].c(a, vy6Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new l47(a, bv6VarArr[i]));
        }
        return new k47(this.o, this.q[b], bv6VarArr);
    }

    @Override
    public final ju6 i() {
        rg0[] rg0VarArr = this.k;
        if (rg0VarArr.length > 0) {
            return rg0VarArr[0].i();
        }
        return s;
    }

    @Override
    public final void k() {
        fl2 fl2Var = this.r;
        if (fl2Var == null) {
            super.k();
            return;
        }
        throw fl2Var;
    }

    @Override
    public final void m(m5c m5cVar) {
        this.j = xec.q(null);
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
    public final void o(bv6 bv6Var) {
        bv6 bv6Var2;
        bv6 bv6Var3;
        k47 k47Var = (k47) bv6Var;
        int i = 0;
        while (true) {
            rg0[] rg0VarArr = this.k;
            if (i < rg0VarArr.length) {
                List list = (List) this.l.get(i);
                boolean[] zArr = k47Var.b;
                bv6[] bv6VarArr = k47Var.a;
                if (zArr[i]) {
                    bv6Var2 = ((hub) bv6VarArr[i]).a;
                } else {
                    bv6Var2 = bv6VarArr[i];
                }
                int i2 = 0;
                while (true) {
                    if (i2 >= list.size()) {
                        break;
                    } else if (((l47) list.get(i2)).b.equals(bv6Var2)) {
                        list.remove(i2);
                        break;
                    } else {
                        i2++;
                    }
                }
                rg0 rg0Var = rg0VarArr[i];
                if (k47Var.b[i]) {
                    bv6Var3 = ((hub) bv6VarArr[i]).a;
                } else {
                    bv6Var3 = bv6VarArr[i];
                }
                rg0Var.o(bv6Var3);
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
    public final void t(ju6 ju6Var) {
        this.k[0].t(ju6Var);
    }

    @Override
    public final z07 u(Integer num, z07 z07Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((l47) list.get(i)).a.equals(z07Var)) {
                return ((l47) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override
    public final void x(Integer num, rg0 rg0Var, qub qubVar) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = qubVar.h();
                this.p = i;
            } else {
                int h = qubVar.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new IOException();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            qub[] qubVarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance(Long.TYPE, i, qubVarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(rg0Var);
            qubVarArr[num.intValue()] = qubVar;
            if (arrayList.isEmpty()) {
                n(qubVarArr[0]);
            }
        }
    }
}
