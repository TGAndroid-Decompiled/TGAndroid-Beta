package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public final class tg7 extends aw2 {
    public static final s67 s;
    public final nj0[] k;
    public final ArrayList l;
    public final wcc[] m;
    public final ArrayList n;
    public final ho2 o;
    public int p;
    public long[][] q;
    public np2 r;

    static {
        f67 f67Var = new f67();
        f67Var.b = "MergingMediaSource";
        s = f67Var.a();
    }

    public tg7(nj0... nj0VarArr) {
        ho2 ho2Var = new ho2((byte) 18);
        this.k = nj0VarArr;
        this.o = ho2Var;
        this.n = new ArrayList(Arrays.asList(nj0VarArr));
        this.p = -1;
        this.l = new ArrayList(nj0VarArr.length);
        for (int i = 0; i < nj0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new wcc[nj0VarArr.length];
        this.q = new long[0];
        ime.b(8, "expectedKeys");
        ime.b(2, "expectedValuesPerKey");
        eu2 c = eu2.c(8);
        ?? obj = new Object();
        ime.b(2, "expectedValuesPerKey");
        new z2(c).h = obj;
    }

    @Override
    public final boolean a(s67 s67Var) {
        nj0[] nj0VarArr = this.k;
        if (nj0VarArr.length <= 0 || !nj0VarArr[0].a(s67Var)) {
            return false;
        }
        return true;
    }

    @Override
    public final j77 c(fd7 fd7Var, b73 b73Var, long j) {
        nj0[] nj0VarArr = this.k;
        int length = nj0VarArr.length;
        j77[] j77VarArr = new j77[length];
        wcc[] wccVarArr = this.m;
        int b = wccVarArr[0].b(fd7Var.a);
        for (int i = 0; i < length; i++) {
            fd7 a = fd7Var.a(wccVarArr[i].l(b));
            j77VarArr[i] = nj0VarArr[i].c(a, b73Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new sg7(a, j77VarArr[i]));
        }
        return new rg7(this.o, this.q[b], j77VarArr);
    }

    @Override
    public final s67 i() {
        nj0[] nj0VarArr = this.k;
        if (nj0VarArr.length > 0) {
            return nj0VarArr[0].i();
        }
        return s;
    }

    @Override
    public final void k() {
        np2 np2Var = this.r;
        if (np2Var == null) {
            super.k();
            return;
        }
        throw np2Var;
    }

    @Override
    public final void m(snc sncVar) {
        this.j = ayc.r(null);
        int i = 0;
        while (true) {
            nj0[] nj0VarArr = this.k;
            if (i < nj0VarArr.length) {
                y(Integer.valueOf(i), nj0VarArr[i]);
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void o(j77 j77Var) {
        j77 j77Var2;
        j77 j77Var3;
        rg7 rg7Var = (rg7) j77Var;
        int i = 0;
        while (true) {
            nj0[] nj0VarArr = this.k;
            if (i < nj0VarArr.length) {
                List list = (List) this.l.get(i);
                boolean[] zArr = rg7Var.b;
                j77[] j77VarArr = rg7Var.a;
                if (zArr[i]) {
                    j77Var2 = ((mcc) j77VarArr[i]).a;
                } else {
                    j77Var2 = j77VarArr[i];
                }
                int i2 = 0;
                while (true) {
                    if (i2 >= list.size()) {
                        break;
                    } else if (((sg7) list.get(i2)).b.equals(j77Var2)) {
                        list.remove(i2);
                        break;
                    } else {
                        i2++;
                    }
                }
                nj0 nj0Var = nj0VarArr[i];
                if (rg7Var.b[i]) {
                    j77Var3 = ((mcc) j77VarArr[i]).a;
                } else {
                    j77Var3 = j77VarArr[i];
                }
                nj0Var.o(j77Var3);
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
    public final void t(s67 s67Var) {
        this.k[0].t(s67Var);
    }

    @Override
    public final fd7 u(Integer num, fd7 fd7Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((sg7) list.get(i)).a.equals(fd7Var)) {
                return ((sg7) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override
    public final void x(Integer num, nj0 nj0Var, wcc wccVar) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = wccVar.h();
                this.p = i;
            } else {
                int h = wccVar.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new IOException();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            wcc[] wccVarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance(Long.TYPE, i, wccVarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(nj0Var);
            wccVarArr[num.intValue()] = wccVar;
            if (arrayList.isEmpty()) {
                n(wccVarArr[0]);
            }
        }
    }
}
