package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;
public final class kd3 {
    public final hh6 a;
    public final wha b;
    public final int[] c;
    public final int d;
    public final ca3 e;
    public final long f;
    public final wo8 g;
    public final id3[] h;
    public aa4 i;
    public u83 j;
    public int k;
    public ti0 l;
    public boolean m;

    public kd3(w41 w41Var, hh6 hh6Var, u83 u83Var, wha whaVar, int i, int[] iArr, aa4 aa4Var, int i2, ca3 ca3Var, long j, boolean z, fi9 fi9Var, wo8 wo8Var) {
        int i3;
        sk9 sk9Var;
        id3[] id3VarArr;
        za4 dv4Var;
        fs4 fs4Var;
        int i4;
        x41 x41Var;
        this.a = hh6Var;
        this.j = u83Var;
        this.b = whaVar;
        this.c = iArr;
        this.i = aa4Var;
        this.d = i2;
        this.e = ca3Var;
        this.k = i;
        this.f = j;
        wo8 wo8Var2 = wo8Var;
        this.g = wo8Var2;
        long d = u83Var.d(i);
        ArrayList a = a();
        this.h = new id3[aa4Var.length()];
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.h.length) {
            sk9 sk9Var2 = (sk9) a.get(aa4Var.j(i6));
            gi0 b0 = whaVar.b0(sk9Var2.b);
            id3[] id3VarArr2 = this.h;
            gi0 gi0Var = b0 == null ? (gi0) sk9Var2.b.get(i5) : b0;
            fs4 fs4Var2 = sk9Var2.a;
            String str = fs4Var2.s;
            if (qm7.l(str)) {
                if (!w41Var.b) {
                    x41Var = null;
                    sk9Var = sk9Var2;
                    id3VarArr = id3VarArr2;
                    x41 x41Var2 = x41Var;
                    long j2 = d;
                    int i7 = i6;
                    id3VarArr[i7] = new id3(j2, sk9Var, gi0Var, x41Var2, 0L, sk9Var.b());
                    i6 = i7 + 1;
                    wo8Var2 = wo8Var;
                    d = j2;
                    i5 = 0;
                } else {
                    dv4Var = new hob(((ktf) w41Var.c).p(fs4Var2), fs4Var2);
                }
            } else {
                if (str == null || (!str.startsWith("video/webm") && !str.startsWith("audio/webm") && !str.startsWith("application/webm") && !str.startsWith("video/x-matroska") && !str.startsWith("audio/x-matroska") && !str.startsWith("application/x-matroska"))) {
                    if (Objects.equals(str, "image/jpeg")) {
                        dv4Var = new em5(1, (byte) 1);
                    } else if (Objects.equals(str, "image/png")) {
                        dv4Var = new in0((byte) 1);
                    } else {
                        if (z) {
                            i3 = 4;
                        } else {
                            i3 = 0;
                        }
                        sk9Var = sk9Var2;
                        id3VarArr = id3VarArr2;
                        dv4Var = new dv4((ktf) w41Var.c, (w41Var.b ? i3 : i3 | 32) | dv4.g(3), null, fi9Var, wo8Var2);
                        fs4Var = fs4Var2;
                    }
                } else {
                    sk9Var = sk9Var2;
                    fs4Var = fs4Var2;
                    id3VarArr = id3VarArr2;
                    if (!w41Var.b) {
                        i4 = 3;
                    } else {
                        i4 = 1;
                    }
                    dv4Var = new ls6((ktf) w41Var.c, i4);
                }
                x41Var = new x41(dv4Var, i2, fs4Var);
                x41 x41Var22 = x41Var;
                long j22 = d;
                int i72 = i6;
                id3VarArr[i72] = new id3(j22, sk9Var, gi0Var, x41Var22, 0L, sk9Var.b());
                i6 = i72 + 1;
                wo8Var2 = wo8Var;
                d = j22;
                i5 = 0;
            }
            sk9Var = sk9Var2;
            fs4Var = fs4Var2;
            id3VarArr = id3VarArr2;
            x41Var = new x41(dv4Var, i2, fs4Var);
            x41 x41Var222 = x41Var;
            long j222 = d;
            int i722 = i6;
            id3VarArr[i722] = new id3(j222, sk9Var, gi0Var, x41Var222, 0L, sk9Var.b());
            i6 = i722 + 1;
            wo8Var2 = wo8Var;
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

    public final id3 b(int i) {
        id3[] id3VarArr = this.h;
        id3 id3Var = id3VarArr[i];
        gi0 b0 = this.b.b0(id3Var.b.b);
        if (b0 != null && !b0.equals(id3Var.c)) {
            id3 id3Var2 = new id3(id3Var.e, id3Var.b, b0, id3Var.a, id3Var.f, id3Var.d);
            id3VarArr[i] = id3Var2;
            return id3Var2;
        }
        return id3Var;
    }
}
