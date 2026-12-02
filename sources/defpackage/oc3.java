package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;
public final class oc3 {
    public final re6 a;
    public final hea b;
    public final int[] c;
    public final int d;
    public final g93 e;
    public final long f;
    public final ll8 g;
    public final mc3[] h;
    public f94 i;
    public y73 j;
    public int k;
    public hi0 l;
    public boolean m;

    public oc3(l41 l41Var, re6 re6Var, y73 y73Var, hea heaVar, int i, int[] iArr, f94 f94Var, int i2, g93 g93Var, long j, boolean z, te9 te9Var, ll8 ll8Var) {
        int i3;
        fh9 fh9Var;
        mc3[] mc3VarArr;
        fa4 zt4Var;
        dr4 dr4Var;
        int i4;
        m41 m41Var;
        this.a = re6Var;
        this.j = y73Var;
        this.b = heaVar;
        this.c = iArr;
        this.i = f94Var;
        this.d = i2;
        this.e = g93Var;
        this.k = i;
        this.f = j;
        ll8 ll8Var2 = ll8Var;
        this.g = ll8Var2;
        long d = y73Var.d(i);
        ArrayList a = a();
        this.h = new mc3[f94Var.length()];
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.h.length) {
            fh9 fh9Var2 = (fh9) a.get(f94Var.j(i6));
            uh0 F = heaVar.F(fh9Var2.b);
            mc3[] mc3VarArr2 = this.h;
            uh0 uh0Var = F == null ? (uh0) fh9Var2.b.get(i5) : F;
            dr4 dr4Var2 = fh9Var2.a;
            String str = dr4Var2.s;
            if (jk7.l(str)) {
                if (!l41Var.b) {
                    m41Var = null;
                    fh9Var = fh9Var2;
                    mc3VarArr = mc3VarArr2;
                    m41 m41Var2 = m41Var;
                    long j2 = d;
                    int i7 = i6;
                    mc3VarArr[i7] = new mc3(j2, fh9Var, uh0Var, m41Var2, 0L, fh9Var.b());
                    i6 = i7 + 1;
                    ll8Var2 = ll8Var;
                    d = j2;
                    i5 = 0;
                } else {
                    zt4Var = new jkb(((mpf) l41Var.c).w(dr4Var2), dr4Var2);
                }
            } else {
                if (str == null || (!str.startsWith("video/webm") && !str.startsWith("audio/webm") && !str.startsWith("application/webm") && !str.startsWith("video/x-matroska") && !str.startsWith("audio/x-matroska") && !str.startsWith("application/x-matroska"))) {
                    if (Objects.equals(str, "image/jpeg")) {
                        zt4Var = new rj5(1, (byte) 1);
                    } else if (Objects.equals(str, "image/png")) {
                        zt4Var = new wm0((byte) 1);
                    } else {
                        if (z) {
                            i3 = 4;
                        } else {
                            i3 = 0;
                        }
                        fh9Var = fh9Var2;
                        mc3VarArr = mc3VarArr2;
                        zt4Var = new zt4((mpf) l41Var.c, (l41Var.b ? i3 : i3 | 32) | zt4.g(3), null, te9Var, ll8Var2);
                        dr4Var = dr4Var2;
                    }
                } else {
                    fh9Var = fh9Var2;
                    dr4Var = dr4Var2;
                    mc3VarArr = mc3VarArr2;
                    if (!l41Var.b) {
                        i4 = 3;
                    } else {
                        i4 = 1;
                    }
                    zt4Var = new up6((mpf) l41Var.c, i4);
                }
                m41Var = new m41(zt4Var, i2, dr4Var);
                m41 m41Var22 = m41Var;
                long j22 = d;
                int i72 = i6;
                mc3VarArr[i72] = new mc3(j22, fh9Var, uh0Var, m41Var22, 0L, fh9Var.b());
                i6 = i72 + 1;
                ll8Var2 = ll8Var;
                d = j22;
                i5 = 0;
            }
            fh9Var = fh9Var2;
            dr4Var = dr4Var2;
            mc3VarArr = mc3VarArr2;
            m41Var = new m41(zt4Var, i2, dr4Var);
            m41 m41Var222 = m41Var;
            long j222 = d;
            int i722 = i6;
            mc3VarArr[i722] = new mc3(j222, fh9Var, uh0Var, m41Var222, 0L, fh9Var.b());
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

    public final mc3 b(int i) {
        mc3[] mc3VarArr = this.h;
        mc3 mc3Var = mc3VarArr[i];
        uh0 F = this.b.F(mc3Var.b.b);
        if (F != null && !F.equals(mc3Var.c)) {
            mc3 mc3Var2 = new mc3(mc3Var.e, mc3Var.b, F, mc3Var.a, mc3Var.f, mc3Var.d);
            mc3VarArr[i] = mc3Var2;
            return mc3Var2;
        }
        return mc3Var;
    }
}
