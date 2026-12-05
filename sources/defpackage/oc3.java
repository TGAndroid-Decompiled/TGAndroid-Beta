package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;
public final class oc3 {
    public final cf6 a;
    public final ofa b;
    public final int[] c;
    public final int d;
    public final g93 e;
    public final long f;
    public final sm8 g;
    public final mc3[] h;
    public f94 i;
    public y73 j;
    public int k;
    public ii0 l;
    public boolean m;

    public oc3(m41 m41Var, cf6 cf6Var, y73 y73Var, ofa ofaVar, int i, int[] iArr, f94 f94Var, int i2, g93 g93Var, long j, boolean z, yf9 yf9Var, sm8 sm8Var) {
        int i3;
        li9 li9Var;
        mc3[] mc3VarArr;
        ea4 iu4Var;
        mr4 mr4Var;
        int i4;
        n41 n41Var;
        this.a = cf6Var;
        this.j = y73Var;
        this.b = ofaVar;
        this.c = iArr;
        this.i = f94Var;
        this.d = i2;
        this.e = g93Var;
        this.k = i;
        this.f = j;
        sm8 sm8Var2 = sm8Var;
        this.g = sm8Var2;
        long d = y73Var.d(i);
        ArrayList a = a();
        this.h = new mc3[f94Var.length()];
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.h.length) {
            li9 li9Var2 = (li9) a.get(f94Var.j(i6));
            vh0 G = ofaVar.G(li9Var2.b);
            mc3[] mc3VarArr2 = this.h;
            vh0 vh0Var = G == null ? (vh0) li9Var2.b.get(i5) : G;
            mr4 mr4Var2 = li9Var2.a;
            String str = mr4Var2.s;
            if (uk7.l(str)) {
                if (!m41Var.b) {
                    n41Var = null;
                    li9Var = li9Var2;
                    mc3VarArr = mc3VarArr2;
                    n41 n41Var2 = n41Var;
                    long j2 = d;
                    int i7 = i6;
                    mc3VarArr[i7] = new mc3(j2, li9Var, vh0Var, n41Var2, 0L, li9Var.b());
                    i6 = i7 + 1;
                    sm8Var2 = sm8Var;
                    d = j2;
                    i5 = 0;
                } else {
                    iu4Var = new wlb(((arf) m41Var.c).w(mr4Var2), mr4Var2);
                }
            } else {
                if (str == null || (!str.startsWith("video/webm") && !str.startsWith("audio/webm") && !str.startsWith("application/webm") && !str.startsWith("video/x-matroska") && !str.startsWith("audio/x-matroska") && !str.startsWith("application/x-matroska"))) {
                    if (Objects.equals(str, "image/jpeg")) {
                        iu4Var = new ak5(1, (byte) 1);
                    } else if (Objects.equals(str, "image/png")) {
                        iu4Var = new xm0((byte) 1);
                    } else {
                        if (z) {
                            i3 = 4;
                        } else {
                            i3 = 0;
                        }
                        li9Var = li9Var2;
                        mc3VarArr = mc3VarArr2;
                        iu4Var = new iu4((arf) m41Var.c, (m41Var.b ? i3 : i3 | 32) | iu4.g(3), null, yf9Var, sm8Var2);
                        mr4Var = mr4Var2;
                    }
                } else {
                    li9Var = li9Var2;
                    mr4Var = mr4Var2;
                    mc3VarArr = mc3VarArr2;
                    if (!m41Var.b) {
                        i4 = 3;
                    } else {
                        i4 = 1;
                    }
                    iu4Var = new fq6((arf) m41Var.c, i4);
                }
                n41Var = new n41(iu4Var, i2, mr4Var);
                n41 n41Var22 = n41Var;
                long j22 = d;
                int i72 = i6;
                mc3VarArr[i72] = new mc3(j22, li9Var, vh0Var, n41Var22, 0L, li9Var.b());
                i6 = i72 + 1;
                sm8Var2 = sm8Var;
                d = j22;
                i5 = 0;
            }
            li9Var = li9Var2;
            mr4Var = mr4Var2;
            mc3VarArr = mc3VarArr2;
            n41Var = new n41(iu4Var, i2, mr4Var);
            n41 n41Var222 = n41Var;
            long j222 = d;
            int i722 = i6;
            mc3VarArr[i722] = new mc3(j222, li9Var, vh0Var, n41Var222, 0L, li9Var.b());
            i6 = i722 + 1;
            sm8Var2 = sm8Var;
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
        vh0 G = this.b.G(mc3Var.b.b);
        if (G != null && !G.equals(mc3Var.c)) {
            mc3 mc3Var2 = new mc3(mc3Var.e, mc3Var.b, G, mc3Var.a, mc3Var.f, mc3Var.d);
            mc3VarArr[i] = mc3Var2;
            return mc3Var2;
        }
        return mc3Var;
    }
}
