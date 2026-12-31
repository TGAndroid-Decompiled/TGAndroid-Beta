package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;
public final class kb3 {
    public final ce6 a;
    public final sca b;
    public final int[] c;
    public final int d;
    public final t73 e;
    public final long f;
    public final pl8 g;
    public final ib3[] h;
    public r84 i;
    public l63 j;
    public int k;
    public dj0 l;
    public boolean m;

    public kb3(t41 t41Var, ce6 ce6Var, l63 l63Var, sca scaVar, int i, int[] iArr, r84 r84Var, int i2, t73 t73Var, long j, boolean z, wd9 wd9Var, pl8 pl8Var) {
        int i3;
        ig9 ig9Var;
        ib3[] ib3VarArr;
        w94 st4Var;
        qq4 qq4Var;
        int i4;
        u41 u41Var;
        this.a = ce6Var;
        this.j = l63Var;
        this.b = scaVar;
        this.c = iArr;
        this.i = r84Var;
        this.d = i2;
        this.e = t73Var;
        this.k = i;
        this.f = j;
        pl8 pl8Var2 = pl8Var;
        this.g = pl8Var2;
        long d = l63Var.d(i);
        ArrayList a = a();
        this.h = new ib3[r84Var.length()];
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.h.length) {
            ig9 ig9Var2 = (ig9) a.get(r84Var.j(i6));
            qi0 H = scaVar.H(ig9Var2.b);
            ib3[] ib3VarArr2 = this.h;
            qi0 qi0Var = H == null ? (qi0) ig9Var2.b.get(i5) : H;
            qq4 qq4Var2 = ig9Var2.a;
            String str = qq4Var2.s;
            if (rj7.l(str)) {
                if (!t41Var.b) {
                    u41Var = null;
                    ig9Var = ig9Var2;
                    ib3VarArr = ib3VarArr2;
                    u41 u41Var2 = u41Var;
                    long j2 = d;
                    int i7 = i6;
                    ib3VarArr[i7] = new ib3(j2, ig9Var, qi0Var, u41Var2, 0L, ig9Var.c());
                    i6 = i7 + 1;
                    pl8Var2 = pl8Var;
                    d = j2;
                    i5 = 0;
                } else {
                    st4Var = new phb(((jri) t41Var.c).v(qq4Var2), qq4Var2);
                }
            } else {
                if (str == null || (!str.startsWith("video/webm") && !str.startsWith("audio/webm") && !str.startsWith("application/webm") && !str.startsWith("video/x-matroska") && !str.startsWith("audio/x-matroska") && !str.startsWith("application/x-matroska"))) {
                    if (Objects.equals(str, "image/jpeg")) {
                        st4Var = new ij5(1, (byte) 1);
                    } else if (Objects.equals(str, "image/png")) {
                        st4Var = new tn0((byte) 1);
                    } else {
                        if (z) {
                            i3 = 4;
                        } else {
                            i3 = 0;
                        }
                        ig9Var = ig9Var2;
                        ib3VarArr = ib3VarArr2;
                        st4Var = new st4((jri) t41Var.c, (t41Var.b ? i3 : i3 | 32) | st4.g(3), null, wd9Var, pl8Var2);
                        qq4Var = qq4Var2;
                    }
                } else {
                    ig9Var = ig9Var2;
                    qq4Var = qq4Var2;
                    ib3VarArr = ib3VarArr2;
                    if (!t41Var.b) {
                        i4 = 3;
                    } else {
                        i4 = 1;
                    }
                    st4Var = new cq6((jri) t41Var.c, i4);
                }
                u41Var = new u41(st4Var, i2, qq4Var);
                u41 u41Var22 = u41Var;
                long j22 = d;
                int i72 = i6;
                ib3VarArr[i72] = new ib3(j22, ig9Var, qi0Var, u41Var22, 0L, ig9Var.c());
                i6 = i72 + 1;
                pl8Var2 = pl8Var;
                d = j22;
                i5 = 0;
            }
            ig9Var = ig9Var2;
            qq4Var = qq4Var2;
            ib3VarArr = ib3VarArr2;
            u41Var = new u41(st4Var, i2, qq4Var);
            u41 u41Var222 = u41Var;
            long j222 = d;
            int i722 = i6;
            ib3VarArr[i722] = new ib3(j222, ig9Var, qi0Var, u41Var222, 0L, ig9Var.c());
            i6 = i722 + 1;
            pl8Var2 = pl8Var;
            d = j222;
            i5 = 0;
        }
    }

    public final ArrayList a() {
        List list = this.j.b(this.k).c;
        ArrayList arrayList = new ArrayList();
        for (int i : this.c) {
            arrayList.addAll(((ia) list.get(i)).c);
        }
        return arrayList;
    }

    public final ib3 b(int i) {
        ib3[] ib3VarArr = this.h;
        ib3 ib3Var = ib3VarArr[i];
        qi0 H = this.b.H(ib3Var.b.b);
        if (H != null && !H.equals(ib3Var.c)) {
            ib3 ib3Var2 = new ib3(ib3Var.e, ib3Var.b, H, ib3Var.a, ib3Var.f, ib3Var.d);
            ib3VarArr[i] = ib3Var2;
            return ib3Var2;
        }
        return ib3Var;
    }
}
