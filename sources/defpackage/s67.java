package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public final class s67 extends or2 {
    public static final ww6 s;
    public final li0[] k;
    public final ArrayList l;
    public final zye[] m;
    public final ArrayList n;
    public final fk7 o;
    public int p;
    public long[][] q;
    public el2 r;

    static {
        kw6 kw6Var = new kw6();
        kw6Var.b = "MergingMediaSource";
        s = kw6Var.a();
    }

    public s67(li0... li0VarArr) {
        fk7 fk7Var = new fk7((byte) 18);
        this.k = li0VarArr;
        this.o = fk7Var;
        this.n = new ArrayList(Arrays.asList(li0VarArr));
        this.p = -1;
        this.l = new ArrayList(li0VarArr.length);
        for (int i = 0; i < li0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new zye[li0VarArr.length];
        this.q = new long[0];
        knh.b(8, "expectedKeys");
        knh.b(2, "expectedValuesPerKey");
        sp2 c = sp2.c(8);
        ?? obj = new Object();
        knh.b(2, "expectedValuesPerKey");
        new a3(c).h = obj;
    }

    @Override
    public final boolean a(ww6 ww6Var) {
        li0[] li0VarArr = this.k;
        if (li0VarArr.length <= 0 || !li0VarArr[0].a(ww6Var)) {
            return false;
        }
        return true;
    }

    @Override
    public final px6 c(k37 k37Var, oh2 oh2Var, long j) {
        li0[] li0VarArr = this.k;
        int length = li0VarArr.length;
        px6[] px6VarArr = new px6[length];
        zye[] zyeVarArr = this.m;
        int b = zyeVarArr[0].b(k37Var.a);
        for (int i = 0; i < length; i++) {
            k37 a = k37Var.a(zyeVarArr[i].l(b));
            px6VarArr[i] = li0VarArr[i].c(a, oh2Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new r67(a, px6VarArr[i]));
        }
        return new q67(this.o, this.q[b], px6VarArr);
    }

    @Override
    public final ww6 i() {
        li0[] li0VarArr = this.k;
        if (li0VarArr.length > 0) {
            return li0VarArr[0].i();
        }
        return s;
    }

    @Override
    public final void k() {
        el2 el2Var = this.r;
        if (el2Var == null) {
            super.k();
            return;
        }
        throw el2Var;
    }

    @Override
    public final void m(l9f l9fVar) {
        this.j = pjf.r(null);
        int i = 0;
        while (true) {
            li0[] li0VarArr = this.k;
            if (i < li0VarArr.length) {
                y(Integer.valueOf(i), li0VarArr[i]);
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void o(px6 px6Var) {
        px6 px6Var2;
        px6 px6Var3;
        q67 q67Var = (q67) px6Var;
        int i = 0;
        while (true) {
            li0[] li0VarArr = this.k;
            if (i < li0VarArr.length) {
                List list = (List) this.l.get(i);
                boolean[] zArr = q67Var.b;
                px6[] px6VarArr = q67Var.a;
                if (zArr[i]) {
                    px6Var2 = ((pye) px6VarArr[i]).a;
                } else {
                    px6Var2 = px6VarArr[i];
                }
                int i2 = 0;
                while (true) {
                    if (i2 >= list.size()) {
                        break;
                    } else if (((r67) list.get(i2)).b.equals(px6Var2)) {
                        list.remove(i2);
                        break;
                    } else {
                        i2++;
                    }
                }
                li0 li0Var = li0VarArr[i];
                if (q67Var.b[i]) {
                    px6Var3 = ((pye) px6VarArr[i]).a;
                } else {
                    px6Var3 = px6VarArr[i];
                }
                li0Var.o(px6Var3);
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
    public final void t(ww6 ww6Var) {
        this.k[0].t(ww6Var);
    }

    @Override
    public final k37 u(Integer num, k37 k37Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((r67) list.get(i)).a.equals(k37Var)) {
                return ((r67) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override
    public final void x(Integer num, li0 li0Var, zye zyeVar) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = zyeVar.h();
                this.p = i;
            } else {
                int h = zyeVar.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new IOException();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            zye[] zyeVarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance(Long.TYPE, i, zyeVarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(li0Var);
            zyeVarArr[num.intValue()] = zyeVar;
            if (arrayList.isEmpty()) {
                n(zyeVarArr[0]);
            }
        }
    }
}
