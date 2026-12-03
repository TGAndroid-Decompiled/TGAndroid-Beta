package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;
public final class pc3 {
    public final se6 a;
    public final hea b;
    public final int[] c;
    public final int d;
    public final h93 e;
    public final long f;
    public final ll8 g;
    public final nc3[] h;
    public g94 i;
    public z73 j;
    public int k;
    public ii0 l;
    public boolean m;

    public pc3(m41 m41Var, se6 se6Var, z73 z73Var, hea heaVar, int i, int[] iArr, g94 g94Var, int i2, h93 h93Var, long j, boolean z, te9 te9Var, ll8 ll8Var) {
        int i3;
        fh9 fh9Var;
        nc3[] nc3VarArr;
        fa4 au4Var;
        er4 er4Var;
        int i4;
        n41 n41Var;
        this.a = se6Var;
        this.j = z73Var;
        this.b = heaVar;
        this.c = iArr;
        this.i = g94Var;
        this.d = i2;
        this.e = h93Var;
        this.k = i;
        this.f = j;
        ll8 ll8Var2 = ll8Var;
        this.g = ll8Var2;
        long d = z73Var.d(i);
        ArrayList a = a();
        this.h = new nc3[g94Var.length()];
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.h.length) {
            fh9 fh9Var2 = (fh9) a.get(g94Var.j(i6));
            vh0 F = heaVar.F(fh9Var2.b);
            nc3[] nc3VarArr2 = this.h;
            vh0 vh0Var = F == null ? (vh0) fh9Var2.b.get(i5) : F;
            er4 er4Var2 = fh9Var2.a;
            String str = er4Var2.s;
            if (jk7.l(str)) {
                if (!m41Var.b) {
                    n41Var = null;
                    fh9Var = fh9Var2;
                    nc3VarArr = nc3VarArr2;
                    n41 n41Var2 = n41Var;
                    long j2 = d;
                    int i7 = i6;
                    nc3VarArr[i7] = new nc3(j2, fh9Var, vh0Var, n41Var2, 0L, fh9Var.b());
                    i6 = i7 + 1;
                    ll8Var2 = ll8Var;
                    d = j2;
                    i5 = 0;
                } else {
                    au4Var = new jkb(((lpf) m41Var.c).w(er4Var2), er4Var2);
                }
            } else {
                if (str == null || (!str.startsWith("video/webm") && !str.startsWith("audio/webm") && !str.startsWith("application/webm") && !str.startsWith("video/x-matroska") && !str.startsWith("audio/x-matroska") && !str.startsWith("application/x-matroska"))) {
                    if (Objects.equals(str, "image/jpeg")) {
                        au4Var = new sj5(1, (byte) 1);
                    } else if (Objects.equals(str, "image/png")) {
                        au4Var = new xm0((byte) 1);
                    } else {
                        if (z) {
                            i3 = 4;
                        } else {
                            i3 = 0;
                        }
                        fh9Var = fh9Var2;
                        nc3VarArr = nc3VarArr2;
                        au4Var = new au4((lpf) m41Var.c, (m41Var.b ? i3 : i3 | 32) | au4.g(3), null, te9Var, ll8Var2);
                        er4Var = er4Var2;
                    }
                } else {
                    fh9Var = fh9Var2;
                    er4Var = er4Var2;
                    nc3VarArr = nc3VarArr2;
                    if (!m41Var.b) {
                        i4 = 3;
                    } else {
                        i4 = 1;
                    }
                    au4Var = new vp6((lpf) m41Var.c, i4);
                }
                n41Var = new n41(au4Var, i2, er4Var);
                n41 n41Var22 = n41Var;
                long j22 = d;
                int i72 = i6;
                nc3VarArr[i72] = new nc3(j22, fh9Var, vh0Var, n41Var22, 0L, fh9Var.b());
                i6 = i72 + 1;
                ll8Var2 = ll8Var;
                d = j22;
                i5 = 0;
            }
            fh9Var = fh9Var2;
            er4Var = er4Var2;
            nc3VarArr = nc3VarArr2;
            n41Var = new n41(au4Var, i2, er4Var);
            n41 n41Var222 = n41Var;
            long j222 = d;
            int i722 = i6;
            nc3VarArr[i722] = new nc3(j222, fh9Var, vh0Var, n41Var222, 0L, fh9Var.b());
            i6 = i722 + 1;
            ll8Var2 = ll8Var;
            d = j222;
            i5 = 0;
        }
    }

    public final ArrayList a() {
        List list = this.j.b(this.k).c;
        ArrayList arrayList = new ArrayList();
        for (int i : this.c) {
            arrayList.addAll(((fa) list.get(i)).c);
        }
        return arrayList;
    }

    public final nc3 b(int i) {
        nc3[] nc3VarArr = this.h;
        nc3 nc3Var = nc3VarArr[i];
        vh0 F = this.b.F(nc3Var.b.b);
        if (F != null && !F.equals(nc3Var.c)) {
            nc3 nc3Var2 = new nc3(nc3Var.e, nc3Var.b, F, nc3Var.a, nc3Var.f, nc3Var.d);
            nc3VarArr[i] = nc3Var2;
            return nc3Var2;
        }
        return nc3Var;
    }
}
