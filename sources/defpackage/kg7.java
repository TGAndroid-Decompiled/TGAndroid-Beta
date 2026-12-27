package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public final class kg7 extends sv2 {
    public static final l67 s;
    public final kj0[] k;
    public final ArrayList l;
    public final awd[] m;
    public final ArrayList n;
    public final zn2 o;
    public int p;
    public long[][] q;
    public fp2 r;

    static {
        y57 y57Var = new y57();
        y57Var.b = "MergingMediaSource";
        s = y57Var.a();
    }

    public kg7(kj0... kj0VarArr) {
        zn2 zn2Var = new zn2((byte) 18);
        this.k = kj0VarArr;
        this.o = zn2Var;
        this.n = new ArrayList(Arrays.asList(kj0VarArr));
        this.p = -1;
        this.l = new ArrayList(kj0VarArr.length);
        for (int i = 0; i < kj0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new awd[kj0VarArr.length];
        this.q = new long[0];
        u5g.b(8, "expectedKeys");
        u5g.b(2, "expectedValuesPerKey");
        wt2 c = wt2.c(8);
        ?? obj = new Object();
        u5g.b(2, "expectedValuesPerKey");
        new z2(c).h = obj;
    }

    @Override
    public final boolean a(l67 l67Var) {
        kj0[] kj0VarArr = this.k;
        if (kj0VarArr.length <= 0 || !kj0VarArr[0].a(l67Var)) {
            return false;
        }
        return true;
    }

    @Override
    public final c77 c(xc7 xc7Var, t63 t63Var, long j) {
        kj0[] kj0VarArr = this.k;
        int length = kj0VarArr.length;
        c77[] c77VarArr = new c77[length];
        awd[] awdVarArr = this.m;
        int b = awdVarArr[0].b(xc7Var.a);
        for (int i = 0; i < length; i++) {
            xc7 a = xc7Var.a(awdVarArr[i].l(b));
            c77VarArr[i] = kj0VarArr[i].c(a, t63Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new jg7(a, c77VarArr[i]));
        }
        return new ig7(this.o, this.q[b], c77VarArr);
    }

    @Override
    public final l67 i() {
        kj0[] kj0VarArr = this.k;
        if (kj0VarArr.length > 0) {
            return kj0VarArr[0].i();
        }
        return s;
    }

    @Override
    public final void k() {
        fp2 fp2Var = this.r;
        if (fp2Var == null) {
            super.k();
            return;
        }
        throw fp2Var;
    }

    @Override
    public final void m(w6e w6eVar) {
        this.j = ghe.r(null);
        int i = 0;
        while (true) {
            kj0[] kj0VarArr = this.k;
            if (i < kj0VarArr.length) {
                y(Integer.valueOf(i), kj0VarArr[i]);
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void o(c77 c77Var) {
        c77 c77Var2;
        c77 c77Var3;
        ig7 ig7Var = (ig7) c77Var;
        int i = 0;
        while (true) {
            kj0[] kj0VarArr = this.k;
            if (i < kj0VarArr.length) {
                List list = (List) this.l.get(i);
                boolean[] zArr = ig7Var.b;
                c77[] c77VarArr = ig7Var.a;
                if (zArr[i]) {
                    c77Var2 = ((qvd) c77VarArr[i]).a;
                } else {
                    c77Var2 = c77VarArr[i];
                }
                int i2 = 0;
                while (true) {
                    if (i2 >= list.size()) {
                        break;
                    } else if (((jg7) list.get(i2)).b.equals(c77Var2)) {
                        list.remove(i2);
                        break;
                    } else {
                        i2++;
                    }
                }
                kj0 kj0Var = kj0VarArr[i];
                if (ig7Var.b[i]) {
                    c77Var3 = ((qvd) c77VarArr[i]).a;
                } else {
                    c77Var3 = c77VarArr[i];
                }
                kj0Var.o(c77Var3);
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
    public final void t(l67 l67Var) {
        this.k[0].t(l67Var);
    }

    @Override
    public final xc7 u(Integer num, xc7 xc7Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((jg7) list.get(i)).a.equals(xc7Var)) {
                return ((jg7) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override
    public final void x(Integer num, kj0 kj0Var, awd awdVar) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = awdVar.h();
                this.p = i;
            } else {
                int h = awdVar.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new IOException();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            awd[] awdVarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance(Long.TYPE, i, awdVarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(kj0Var);
            awdVarArr[num.intValue()] = awdVar;
            if (arrayList.isEmpty()) {
                n(awdVarArr[0]);
            }
        }
    }
}
