package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public final class g57 extends is2 {
    public static final dv6 s;
    public final sh0[] k;
    public final ArrayList l;
    public final cvb[] m;
    public final ArrayList n;
    public final vi7 o;
    public int p;
    public long[][] q;
    public dm2 r;

    static {
        qu6 qu6Var = new qu6();
        qu6Var.a = "MergingMediaSource";
        s = qu6Var.a();
    }

    public g57(sh0... sh0VarArr) {
        vi7 vi7Var = new vi7((byte) 17);
        this.k = sh0VarArr;
        this.o = vi7Var;
        this.n = new ArrayList(Arrays.asList(sh0VarArr));
        this.p = -1;
        this.l = new ArrayList(sh0VarArr.length);
        for (int i = 0; i < sh0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new cvb[sh0VarArr.length];
        this.q = new long[0];
        qzd.b(8, "expectedKeys");
        qzd.b(2, "expectedValuesPerKey");
        rq2 c = rq2.c(8);
        ?? obj = new Object();
        qzd.b(2, "expectedValuesPerKey");
        new kl7(c).h = obj;
    }

    @Override
    public final boolean a(dv6 dv6Var) {
        sh0[] sh0VarArr = this.k;
        if (sh0VarArr.length <= 0 || !sh0VarArr[0].a(dv6Var)) {
            return false;
        }
        return true;
    }

    @Override
    public final vv6 c(s17 s17Var, oz6 oz6Var, long j) {
        sh0[] sh0VarArr = this.k;
        int length = sh0VarArr.length;
        vv6[] vv6VarArr = new vv6[length];
        cvb[] cvbVarArr = this.m;
        int b = cvbVarArr[0].b(s17Var.a);
        for (int i = 0; i < length; i++) {
            s17 a = s17Var.a(cvbVarArr[i].l(b));
            vv6VarArr[i] = sh0VarArr[i].c(a, oz6Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new f57(a, vv6VarArr[i]));
        }
        return new e57(this.o, this.q[b], vv6VarArr);
    }

    @Override
    public final dv6 i() {
        sh0[] sh0VarArr = this.k;
        if (sh0VarArr.length > 0) {
            return sh0VarArr[0].i();
        }
        return s;
    }

    @Override
    public final void k() {
        dm2 dm2Var = this.r;
        if (dm2Var == null) {
            super.k();
            return;
        }
        throw dm2Var;
    }

    @Override
    public final void m(w5c w5cVar) {
        this.j = ifc.q(null);
        int i = 0;
        while (true) {
            sh0[] sh0VarArr = this.k;
            if (i < sh0VarArr.length) {
                y(Integer.valueOf(i), sh0VarArr[i]);
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void o(vv6 vv6Var) {
        vv6 vv6Var2;
        vv6 vv6Var3;
        e57 e57Var = (e57) vv6Var;
        int i = 0;
        while (true) {
            sh0[] sh0VarArr = this.k;
            if (i < sh0VarArr.length) {
                List list = (List) this.l.get(i);
                boolean[] zArr = e57Var.b;
                vv6[] vv6VarArr = e57Var.a;
                if (zArr[i]) {
                    vv6Var2 = ((tub) vv6VarArr[i]).a;
                } else {
                    vv6Var2 = vv6VarArr[i];
                }
                int i2 = 0;
                while (true) {
                    if (i2 >= list.size()) {
                        break;
                    } else if (((f57) list.get(i2)).b.equals(vv6Var2)) {
                        list.remove(i2);
                        break;
                    } else {
                        i2++;
                    }
                }
                sh0 sh0Var = sh0VarArr[i];
                if (e57Var.b[i]) {
                    vv6Var3 = ((tub) vv6VarArr[i]).a;
                } else {
                    vv6Var3 = vv6VarArr[i];
                }
                sh0Var.o(vv6Var3);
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
    public final void t(dv6 dv6Var) {
        this.k[0].t(dv6Var);
    }

    @Override
    public final s17 u(Integer num, s17 s17Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((f57) list.get(i)).a.equals(s17Var)) {
                return ((f57) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override
    public final void x(Integer num, sh0 sh0Var, cvb cvbVar) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = cvbVar.h();
                this.p = i;
            } else {
                int h = cvbVar.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new IOException();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            cvb[] cvbVarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance(Long.TYPE, i, cvbVarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(sh0Var);
            cvbVarArr[num.intValue()] = cvbVar;
            if (arrayList.isEmpty()) {
                n(cvbVarArr[0]);
            }
        }
    }
}
