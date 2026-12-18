package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public final class gf7 extends xu2 {
    public static final g57 s;
    public final ni0[] k;
    public final ArrayList l;
    public final uac[] m;
    public final ArrayList n;
    public final en2 o;
    public int p;
    public long[][] q;
    public lo2 r;

    static {
        t47 t47Var = new t47();
        t47Var.b = "MergingMediaSource";
        s = t47Var.a();
    }

    public gf7(ni0... ni0VarArr) {
        en2 en2Var = new en2((byte) 18);
        this.k = ni0VarArr;
        this.o = en2Var;
        this.n = new ArrayList(Arrays.asList(ni0VarArr));
        this.p = -1;
        this.l = new ArrayList(ni0VarArr.length);
        for (int i = 0; i < ni0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new uac[ni0VarArr.length];
        this.q = new long[0];
        sje.b(8, "expectedKeys");
        sje.b(2, "expectedValuesPerKey");
        bt2 c = bt2.c(8);
        ?? obj = new Object();
        sje.b(2, "expectedValuesPerKey");
        new z2(c).h = obj;
    }

    @Override
    public final boolean a(g57 g57Var) {
        ni0[] ni0VarArr = this.k;
        if (ni0VarArr.length <= 0 || !ni0VarArr[0].a(g57Var)) {
            return false;
        }
        return true;
    }

    @Override
    public final x57 c(sb7 sb7Var, re3 re3Var, long j) {
        ni0[] ni0VarArr = this.k;
        int length = ni0VarArr.length;
        x57[] x57VarArr = new x57[length];
        uac[] uacVarArr = this.m;
        int b = uacVarArr[0].b(sb7Var.a);
        for (int i = 0; i < length; i++) {
            sb7 a = sb7Var.a(uacVarArr[i].l(b));
            x57VarArr[i] = ni0VarArr[i].c(a, re3Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new ff7(a, x57VarArr[i]));
        }
        return new ef7(this.o, this.q[b], x57VarArr);
    }

    @Override
    public final g57 i() {
        ni0[] ni0VarArr = this.k;
        if (ni0VarArr.length > 0) {
            return ni0VarArr[0].i();
        }
        return s;
    }

    @Override
    public final void k() {
        lo2 lo2Var = this.r;
        if (lo2Var == null) {
            super.k();
            return;
        }
        throw lo2Var;
    }

    @Override
    public final void m(olc olcVar) {
        this.j = ovc.r(null);
        int i = 0;
        while (true) {
            ni0[] ni0VarArr = this.k;
            if (i < ni0VarArr.length) {
                y(Integer.valueOf(i), ni0VarArr[i]);
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void o(x57 x57Var) {
        x57 x57Var2;
        x57 x57Var3;
        ef7 ef7Var = (ef7) x57Var;
        int i = 0;
        while (true) {
            ni0[] ni0VarArr = this.k;
            if (i < ni0VarArr.length) {
                List list = (List) this.l.get(i);
                boolean[] zArr = ef7Var.b;
                x57[] x57VarArr = ef7Var.a;
                if (zArr[i]) {
                    x57Var2 = ((kac) x57VarArr[i]).a;
                } else {
                    x57Var2 = x57VarArr[i];
                }
                int i2 = 0;
                while (true) {
                    if (i2 >= list.size()) {
                        break;
                    } else if (((ff7) list.get(i2)).b.equals(x57Var2)) {
                        list.remove(i2);
                        break;
                    } else {
                        i2++;
                    }
                }
                ni0 ni0Var = ni0VarArr[i];
                if (ef7Var.b[i]) {
                    x57Var3 = ((kac) x57VarArr[i]).a;
                } else {
                    x57Var3 = x57VarArr[i];
                }
                ni0Var.o(x57Var3);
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
    public final void t(g57 g57Var) {
        this.k[0].t(g57Var);
    }

    @Override
    public final sb7 u(Integer num, sb7 sb7Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((ff7) list.get(i)).a.equals(sb7Var)) {
                return ((ff7) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override
    public final void x(Integer num, ni0 ni0Var, uac uacVar) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = uacVar.h();
                this.p = i;
            } else {
                int h = uacVar.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new IOException();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            uac[] uacVarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance(Long.TYPE, i, uacVarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(ni0Var);
            uacVarArr[num.intValue()] = uacVar;
            if (arrayList.isEmpty()) {
                n(uacVarArr[0]);
            }
        }
    }
}
