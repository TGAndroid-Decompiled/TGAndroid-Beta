package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public final class m67 extends fs2 {
    public static final iw6 s;
    public final ch0[] k;
    public final ArrayList l;
    public final zwb[] m;
    public final ArrayList n;
    public final ck7 o;
    public int p;
    public long[][] q;
    public zl2 r;

    static {
        vv6 vv6Var = new vv6();
        vv6Var.a = "MergingMediaSource";
        s = vv6Var.a();
    }

    public m67(ch0... ch0VarArr) {
        ck7 ck7Var = new ck7((byte) 17);
        this.k = ch0VarArr;
        this.o = ck7Var;
        this.n = new ArrayList(Arrays.asList(ch0VarArr));
        this.p = -1;
        this.l = new ArrayList(ch0VarArr.length);
        for (int i = 0; i < ch0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new zwb[ch0VarArr.length];
        this.q = new long[0];
        b2e.b(8, "expectedKeys");
        b2e.b(2, "expectedValuesPerKey");
        oq2 c = oq2.c(8);
        ?? obj = new Object();
        b2e.b(2, "expectedValuesPerKey");
        new qm7(c).h = obj;
    }

    @Override
    public final boolean a(iw6 iw6Var) {
        ch0[] ch0VarArr = this.k;
        if (ch0VarArr.length <= 0 || !ch0VarArr[0].a(iw6Var)) {
            return false;
        }
        return true;
    }

    @Override
    public final bx6 c(y27 y27Var, u07 u07Var, long j) {
        ch0[] ch0VarArr = this.k;
        int length = ch0VarArr.length;
        bx6[] bx6VarArr = new bx6[length];
        zwb[] zwbVarArr = this.m;
        int b = zwbVarArr[0].b(y27Var.a);
        for (int i = 0; i < length; i++) {
            y27 a = y27Var.a(zwbVarArr[i].l(b));
            bx6VarArr[i] = ch0VarArr[i].c(a, u07Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new l67(a, bx6VarArr[i]));
        }
        return new k67(this.o, this.q[b], bx6VarArr);
    }

    @Override
    public final iw6 i() {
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
    public final void m(v7c v7cVar) {
        this.j = ghc.q(null);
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
    public final void o(bx6 bx6Var) {
        bx6 bx6Var2;
        bx6 bx6Var3;
        k67 k67Var = (k67) bx6Var;
        int i = 0;
        while (true) {
            ch0[] ch0VarArr = this.k;
            if (i < ch0VarArr.length) {
                List list = (List) this.l.get(i);
                boolean[] zArr = k67Var.b;
                bx6[] bx6VarArr = k67Var.a;
                if (zArr[i]) {
                    bx6Var2 = ((qwb) bx6VarArr[i]).a;
                } else {
                    bx6Var2 = bx6VarArr[i];
                }
                int i2 = 0;
                while (true) {
                    if (i2 >= list.size()) {
                        break;
                    } else if (((l67) list.get(i2)).b.equals(bx6Var2)) {
                        list.remove(i2);
                        break;
                    } else {
                        i2++;
                    }
                }
                ch0 ch0Var = ch0VarArr[i];
                if (k67Var.b[i]) {
                    bx6Var3 = ((qwb) bx6VarArr[i]).a;
                } else {
                    bx6Var3 = bx6VarArr[i];
                }
                ch0Var.o(bx6Var3);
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
    public final void t(iw6 iw6Var) {
        this.k[0].t(iw6Var);
    }

    @Override
    public final y27 u(Integer num, y27 y27Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((l67) list.get(i)).a.equals(y27Var)) {
                return ((l67) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override
    public final void x(Integer num, ch0 ch0Var, zwb zwbVar) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = zwbVar.h();
                this.p = i;
            } else {
                int h = zwbVar.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new IOException();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            zwb[] zwbVarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance(Long.TYPE, i, zwbVarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(ch0Var);
            zwbVarArr[num.intValue()] = zwbVar;
            if (arrayList.isEmpty()) {
                n(zwbVarArr[0]);
            }
        }
    }
}
