package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;
public final class vb3 {
    public final xd6 a;
    public final rda b;
    public final int[] c;
    public final int d;
    public final n83 e;
    public final long f;
    public final tk8 g;
    public final tb3[] h;
    public l84 i;
    public f73 j;
    public int k;
    public uh0 l;
    public boolean m;

    public vb3(z31 z31Var, xd6 xd6Var, f73 f73Var, rda rdaVar, int i, int[] iArr, l84 l84Var, int i2, n83 n83Var, long j, boolean z, ce9 ce9Var, tk8 tk8Var) {
        int i3;
        pg9 pg9Var;
        tb3[] tb3VarArr;
        l94 gt4Var;
        kq4 kq4Var;
        int i4;
        a41 a41Var;
        this.a = xd6Var;
        this.j = f73Var;
        this.b = rdaVar;
        this.c = iArr;
        this.i = l84Var;
        this.d = i2;
        this.e = n83Var;
        this.k = i;
        this.f = j;
        tk8 tk8Var2 = tk8Var;
        this.g = tk8Var2;
        long d = f73Var.d(i);
        ArrayList a = a();
        this.h = new tb3[l84Var.length()];
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.h.length) {
            pg9 pg9Var2 = (pg9) a.get(l84Var.j(i6));
            hh0 F = rdaVar.F(pg9Var2.b);
            tb3[] tb3VarArr2 = this.h;
            hh0 hh0Var = F == null ? (hh0) pg9Var2.b.get(i5) : F;
            kq4 kq4Var2 = pg9Var2.a;
            String str = kq4Var2.s;
            if (pj7.l(str)) {
                if (!z31Var.b) {
                    a41Var = null;
                    pg9Var = pg9Var2;
                    tb3VarArr = tb3VarArr2;
                    a41 a41Var2 = a41Var;
                    long j2 = d;
                    int i7 = i6;
                    tb3VarArr[i7] = new tb3(j2, pg9Var, hh0Var, a41Var2, 0L, pg9Var.b());
                    i6 = i7 + 1;
                    tk8Var2 = tk8Var;
                    d = j2;
                    i5 = 0;
                } else {
                    gt4Var = new pjb(((lof) z31Var.c).v(kq4Var2), kq4Var2);
                }
            } else {
                if (str == null || (!str.startsWith("video/webm") && !str.startsWith("audio/webm") && !str.startsWith("application/webm") && !str.startsWith("video/x-matroska") && !str.startsWith("audio/x-matroska") && !str.startsWith("application/x-matroska"))) {
                    if (Objects.equals(str, "image/jpeg")) {
                        gt4Var = new xi5(1, (byte) 1);
                    } else if (Objects.equals(str, "image/png")) {
                        gt4Var = new km0((byte) 1);
                    } else {
                        if (z) {
                            i3 = 4;
                        } else {
                            i3 = 0;
                        }
                        pg9Var = pg9Var2;
                        tb3VarArr = tb3VarArr2;
                        gt4Var = new gt4((lof) z31Var.c, (z31Var.b ? i3 : i3 | 32) | gt4.g(3), null, ce9Var, tk8Var2);
                        kq4Var = kq4Var2;
                    }
                } else {
                    pg9Var = pg9Var2;
                    kq4Var = kq4Var2;
                    tb3VarArr = tb3VarArr2;
                    if (!z31Var.b) {
                        i4 = 3;
                    } else {
                        i4 = 1;
                    }
                    gt4Var = new bp6((lof) z31Var.c, i4);
                }
                a41Var = new a41(gt4Var, i2, kq4Var);
                a41 a41Var22 = a41Var;
                long j22 = d;
                int i72 = i6;
                tb3VarArr[i72] = new tb3(j22, pg9Var, hh0Var, a41Var22, 0L, pg9Var.b());
                i6 = i72 + 1;
                tk8Var2 = tk8Var;
                d = j22;
                i5 = 0;
            }
            pg9Var = pg9Var2;
            kq4Var = kq4Var2;
            tb3VarArr = tb3VarArr2;
            a41Var = new a41(gt4Var, i2, kq4Var);
            a41 a41Var222 = a41Var;
            long j222 = d;
            int i722 = i6;
            tb3VarArr[i722] = new tb3(j222, pg9Var, hh0Var, a41Var222, 0L, pg9Var.b());
            i6 = i722 + 1;
            tk8Var2 = tk8Var;
            d = j222;
            i5 = 0;
        }
    }

    public final ArrayList a() {
        List list = this.j.b(this.k).c;
        ArrayList arrayList = new ArrayList();
        for (int i : this.c) {
            arrayList.addAll(((ea) list.get(i)).c);
        }
        return arrayList;
    }

    public final tb3 b(int i) {
        tb3[] tb3VarArr = this.h;
        tb3 tb3Var = tb3VarArr[i];
        hh0 F = this.b.F(tb3Var.b.b);
        if (F != null && !F.equals(tb3Var.c)) {
            tb3 tb3Var2 = new tb3(tb3Var.e, tb3Var.b, F, tb3Var.a, tb3Var.f, tb3Var.d);
            tb3VarArr[i] = tb3Var2;
            return tb3Var2;
        }
        return tb3Var;
    }
}
