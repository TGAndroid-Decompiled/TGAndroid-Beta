package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;
public final class tc3 {
    public final hf6 a;
    public final zfa b;
    public final int[] c;
    public final int d;
    public final l93 e;
    public final long f;
    public final zm8 g;
    public final rc3[] h;
    public j94 i;
    public d83 j;
    public int k;
    public ni0 l;
    public boolean m;

    public tc3(r41 r41Var, hf6 hf6Var, d83 d83Var, zfa zfaVar, int i, int[] iArr, j94 j94Var, int i2, l93 l93Var, long j, boolean z, ig9 ig9Var, zm8 zm8Var) {
        int i3;
        wi9 wi9Var;
        rc3[] rc3VarArr;
        ia4 mu4Var;
        or4 or4Var;
        int i4;
        s41 s41Var;
        this.a = hf6Var;
        this.j = d83Var;
        this.b = zfaVar;
        this.c = iArr;
        this.i = j94Var;
        this.d = i2;
        this.e = l93Var;
        this.k = i;
        this.f = j;
        zm8 zm8Var2 = zm8Var;
        this.g = zm8Var2;
        long d = d83Var.d(i);
        ArrayList a = a();
        this.h = new rc3[j94Var.length()];
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.h.length) {
            wi9 wi9Var2 = (wi9) a.get(j94Var.j(i6));
            ai0 G = zfaVar.G(wi9Var2.b);
            rc3[] rc3VarArr2 = this.h;
            ai0 ai0Var = G == null ? (ai0) wi9Var2.b.get(i5) : G;
            or4 or4Var2 = wi9Var2.a;
            String str = or4Var2.s;
            if (al7.l(str)) {
                if (!r41Var.b) {
                    s41Var = null;
                    wi9Var = wi9Var2;
                    rc3VarArr = rc3VarArr2;
                    s41 s41Var2 = s41Var;
                    long j2 = d;
                    int i7 = i6;
                    rc3VarArr[i7] = new rc3(j2, wi9Var, ai0Var, s41Var2, 0L, wi9Var.b());
                    i6 = i7 + 1;
                    zm8Var2 = zm8Var;
                    d = j2;
                    i5 = 0;
                } else {
                    mu4Var = new emb(((grf) r41Var.c).v(or4Var2), or4Var2);
                }
            } else {
                if (str == null || (!str.startsWith("video/webm") && !str.startsWith("audio/webm") && !str.startsWith("application/webm") && !str.startsWith("video/x-matroska") && !str.startsWith("audio/x-matroska") && !str.startsWith("application/x-matroska"))) {
                    if (Objects.equals(str, "image/jpeg")) {
                        mu4Var = new gk5(1, (byte) 1);
                    } else if (Objects.equals(str, "image/png")) {
                        mu4Var = new cn0((byte) 1);
                    } else {
                        if (z) {
                            i3 = 4;
                        } else {
                            i3 = 0;
                        }
                        wi9Var = wi9Var2;
                        rc3VarArr = rc3VarArr2;
                        mu4Var = new mu4((grf) r41Var.c, (r41Var.b ? i3 : i3 | 32) | mu4.g(3), null, ig9Var, zm8Var2);
                        or4Var = or4Var2;
                    }
                } else {
                    wi9Var = wi9Var2;
                    or4Var = or4Var2;
                    rc3VarArr = rc3VarArr2;
                    if (!r41Var.b) {
                        i4 = 3;
                    } else {
                        i4 = 1;
                    }
                    mu4Var = new lq6((grf) r41Var.c, i4);
                }
                s41Var = new s41(mu4Var, i2, or4Var);
                s41 s41Var22 = s41Var;
                long j22 = d;
                int i72 = i6;
                rc3VarArr[i72] = new rc3(j22, wi9Var, ai0Var, s41Var22, 0L, wi9Var.b());
                i6 = i72 + 1;
                zm8Var2 = zm8Var;
                d = j22;
                i5 = 0;
            }
            wi9Var = wi9Var2;
            or4Var = or4Var2;
            rc3VarArr = rc3VarArr2;
            s41Var = new s41(mu4Var, i2, or4Var);
            s41 s41Var222 = s41Var;
            long j222 = d;
            int i722 = i6;
            rc3VarArr[i722] = new rc3(j222, wi9Var, ai0Var, s41Var222, 0L, wi9Var.b());
            i6 = i722 + 1;
            zm8Var2 = zm8Var;
            d = j222;
            i5 = 0;
        }
    }

    public final ArrayList a() {
        List list = this.j.b(this.k).c;
        ArrayList arrayList = new ArrayList();
        for (int i : this.c) {
            arrayList.addAll(((ha) list.get(i)).c);
        }
        return arrayList;
    }

    public final rc3 b(int i) {
        rc3[] rc3VarArr = this.h;
        rc3 rc3Var = rc3VarArr[i];
        ai0 G = this.b.G(rc3Var.b.b);
        if (G != null && !G.equals(rc3Var.c)) {
            rc3 rc3Var2 = new rc3(rc3Var.e, rc3Var.b, G, rc3Var.a, rc3Var.f, rc3Var.d);
            rc3VarArr[i] = rc3Var2;
            return rc3Var2;
        }
        return rc3Var;
    }
}
