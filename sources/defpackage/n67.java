package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public final class n67 extends fs2 {
    public static final jw6 s;
    public final ch0[] k;
    public final ArrayList l;
    public final cxb[] m;
    public final ArrayList n;
    public final dk7 o;
    public int p;
    public long[][] q;
    public zl2 r;

    static {
        wv6 wv6Var = new wv6();
        wv6Var.a = "MergingMediaSource";
        s = wv6Var.a();
    }

    public n67(ch0... ch0VarArr) {
        dk7 dk7Var = new dk7((byte) 17);
        this.k = ch0VarArr;
        this.o = dk7Var;
        this.n = new ArrayList(Arrays.asList(ch0VarArr));
        this.p = -1;
        this.l = new ArrayList(ch0VarArr.length);
        for (int i = 0; i < ch0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new cxb[ch0VarArr.length];
        this.q = new long[0];
        e2e.b(8, "expectedKeys");
        e2e.b(2, "expectedValuesPerKey");
        oq2 c = oq2.c(8);
        ?? obj = new Object();
        e2e.b(2, "expectedValuesPerKey");
        new rm7(c).h = obj;
    }

    @Override
    public final boolean a(jw6 jw6Var) {
        ch0[] ch0VarArr = this.k;
        if (ch0VarArr.length <= 0 || !ch0VarArr[0].a(jw6Var)) {
            return false;
        }
        return true;
    }

    @Override
    public final cx6 c(z27 z27Var, v07 v07Var, long j) {
        ch0[] ch0VarArr = this.k;
        int length = ch0VarArr.length;
        cx6[] cx6VarArr = new cx6[length];
        cxb[] cxbVarArr = this.m;
        int b = cxbVarArr[0].b(z27Var.a);
        for (int i = 0; i < length; i++) {
            z27 a = z27Var.a(cxbVarArr[i].l(b));
            cx6VarArr[i] = ch0VarArr[i].c(a, v07Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new m67(a, cx6VarArr[i]));
        }
        return new l67(this.o, this.q[b], cx6VarArr);
    }

    @Override
    public final jw6 i() {
        ch0[] ch0VarArr = this.k;
        if (ch0VarArr.length > 0) {
            return ch0VarArr[0].i();
        }
        return s;
    }

    @Override
    public final void k() {
        zl2 zl2Var = this.r;
        if (zl2Var == null) {
            super.k();
            return;
        }
        throw zl2Var;
    }

    @Override
    public final void m(y7c y7cVar) {
        this.j = jhc.q(null);
        int i = 0;
        while (true) {
            ch0[] ch0VarArr = this.k;
            if (i < ch0VarArr.length) {
                y(Integer.valueOf(i), ch0VarArr[i]);
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void o(cx6 cx6Var) {
        cx6 cx6Var2;
        cx6 cx6Var3;
        l67 l67Var = (l67) cx6Var;
        int i = 0;
        while (true) {
            ch0[] ch0VarArr = this.k;
            if (i < ch0VarArr.length) {
                List list = (List) this.l.get(i);
                boolean[] zArr = l67Var.b;
                cx6[] cx6VarArr = l67Var.a;
                if (zArr[i]) {
                    cx6Var2 = ((twb) cx6VarArr[i]).a;
                } else {
                    cx6Var2 = cx6VarArr[i];
                }
                int i2 = 0;
                while (true) {
                    if (i2 >= list.size()) {
                        break;
                    } else if (((m67) list.get(i2)).b.equals(cx6Var2)) {
                        list.remove(i2);
                        break;
                    } else {
                        i2++;
                    }
                }
                ch0 ch0Var = ch0VarArr[i];
                if (l67Var.b[i]) {
                    cx6Var3 = ((twb) cx6VarArr[i]).a;
                } else {
                    cx6Var3 = cx6VarArr[i];
                }
                ch0Var.o(cx6Var3);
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
    public final void t(jw6 jw6Var) {
        this.k[0].t(jw6Var);
    }

    @Override
    public final z27 u(Integer num, z27 z27Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((m67) list.get(i)).a.equals(z27Var)) {
                return ((m67) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override
    public final void x(Integer num, ch0 ch0Var, cxb cxbVar) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = cxbVar.h();
                this.p = i;
            } else {
                int h = cxbVar.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new IOException();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            cxb[] cxbVarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance(Long.TYPE, i, cxbVarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(ch0Var);
            cxbVarArr[num.intValue()] = cxbVar;
            if (arrayList.isEmpty()) {
                n(cxbVarArr[0]);
            }
        }
    }
}
