package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public final class k97 extends st2 {
    public static final hz6 s;
    public final bi0[] k;
    public final ArrayList l;
    public final a2c[] m;
    public final ArrayList n;
    public final en7 o;
    public int p;
    public long[][] q;
    public in2 r;

    static {
        uy6 uy6Var = new uy6();
        uy6Var.a = "MergingMediaSource";
        s = uy6Var.a();
    }

    public k97(bi0... bi0VarArr) {
        en7 en7Var = new en7((byte) 17);
        this.k = bi0VarArr;
        this.o = en7Var;
        this.n = new ArrayList(Arrays.asList(bi0VarArr));
        this.p = -1;
        this.l = new ArrayList(bi0VarArr.length);
        for (int i = 0; i < bi0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new a2c[bi0VarArr.length];
        this.q = new long[0];
        i7e.b(8, "expectedKeys");
        i7e.b(2, "expectedValuesPerKey");
        wr2 c = wr2.c(8);
        ?? obj = new Object();
        i7e.b(2, "expectedValuesPerKey");
        new op7(c).h = obj;
    }

    @Override
    public final boolean a(hz6 hz6Var) {
        bi0[] bi0VarArr = this.k;
        if (bi0VarArr.length <= 0 || !bi0VarArr[0].a(hz6Var)) {
            return false;
        }
        return true;
    }

    @Override
    public final zz6 c(w57 w57Var, s37 s37Var, long j) {
        bi0[] bi0VarArr = this.k;
        int length = bi0VarArr.length;
        zz6[] zz6VarArr = new zz6[length];
        a2c[] a2cVarArr = this.m;
        int b = a2cVarArr[0].b(w57Var.a);
        for (int i = 0; i < length; i++) {
            w57 a = w57Var.a(a2cVarArr[i].l(b));
            zz6VarArr[i] = bi0VarArr[i].c(a, s37Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new j97(a, zz6VarArr[i]));
        }
        return new i97(this.o, this.q[b], zz6VarArr);
    }

    @Override
    public final hz6 i() {
        bi0[] bi0VarArr = this.k;
        if (bi0VarArr.length > 0) {
            return bi0VarArr[0].i();
        }
        return s;
    }

    @Override
    public final void k() {
        in2 in2Var = this.r;
        if (in2Var == null) {
            super.k();
            return;
        }
        throw in2Var;
    }

    @Override
    public final void m(ucc uccVar) {
        this.j = gmc.q(null);
        int i = 0;
        while (true) {
            bi0[] bi0VarArr = this.k;
            if (i < bi0VarArr.length) {
                y(Integer.valueOf(i), bi0VarArr[i]);
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void o(zz6 zz6Var) {
        zz6 zz6Var2;
        zz6 zz6Var3;
        i97 i97Var = (i97) zz6Var;
        int i = 0;
        while (true) {
            bi0[] bi0VarArr = this.k;
            if (i < bi0VarArr.length) {
                List list = (List) this.l.get(i);
                boolean[] zArr = i97Var.b;
                zz6[] zz6VarArr = i97Var.a;
                if (zArr[i]) {
                    zz6Var2 = ((r1c) zz6VarArr[i]).a;
                } else {
                    zz6Var2 = zz6VarArr[i];
                }
                int i2 = 0;
                while (true) {
                    if (i2 >= list.size()) {
                        break;
                    } else if (((j97) list.get(i2)).b.equals(zz6Var2)) {
                        list.remove(i2);
                        break;
                    } else {
                        i2++;
                    }
                }
                bi0 bi0Var = bi0VarArr[i];
                if (i97Var.b[i]) {
                    zz6Var3 = ((r1c) zz6VarArr[i]).a;
                } else {
                    zz6Var3 = zz6VarArr[i];
                }
                bi0Var.o(zz6Var3);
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
    public final void t(hz6 hz6Var) {
        this.k[0].t(hz6Var);
    }

    @Override
    public final w57 u(Integer num, w57 w57Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((j97) list.get(i)).a.equals(w57Var)) {
                return ((j97) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override
    public final void x(Integer num, bi0 bi0Var, a2c a2cVar) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = a2cVar.h();
                this.p = i;
            } else {
                int h = a2cVar.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new IOException();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            a2c[] a2cVarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance(Long.TYPE, i, a2cVarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(bi0Var);
            a2cVarArr[num.intValue()] = a2cVar;
            if (arrayList.isEmpty()) {
                n(a2cVarArr[0]);
            }
        }
    }
}
