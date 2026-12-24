package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;
public final class fd3 {
    public final yh6 a;
    public final yja b;
    public final int[] c;
    public final int d;
    public final x93 e;
    public final long f;
    public final sq8 g;
    public final dd3[] h;
    public aa4 i;
    public p83 j;
    public int k;
    public ti0 l;
    public boolean m;

    public fd3(t41 t41Var, yh6 yh6Var, p83 p83Var, yja yjaVar, int i, int[] iArr, aa4 aa4Var, int i2, x93 x93Var, long j, boolean z, gk9 gk9Var, sq8 sq8Var) {
        int i3;
        tm9 tm9Var;
        dd3[] dd3VarArr;
        za4 nv4Var;
        is4 is4Var;
        int i4;
        u41 u41Var;
        this.a = yh6Var;
        this.j = p83Var;
        this.b = yjaVar;
        this.c = iArr;
        this.i = aa4Var;
        this.d = i2;
        this.e = x93Var;
        this.k = i;
        this.f = j;
        sq8 sq8Var2 = sq8Var;
        this.g = sq8Var2;
        long d = p83Var.d(i);
        ArrayList a = a();
        this.h = new dd3[aa4Var.length()];
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.h.length) {
            tm9 tm9Var2 = (tm9) a.get(aa4Var.j(i6));
            gi0 b0 = yjaVar.b0(tm9Var2.b);
            dd3[] dd3VarArr2 = this.h;
            gi0 gi0Var = b0 == null ? (gi0) tm9Var2.b.get(i5) : b0;
            is4 is4Var2 = tm9Var2.a;
            String str = is4Var2.s;
            if (yn7.l(str)) {
                if (!t41Var.b) {
                    u41Var = null;
                    tm9Var = tm9Var2;
                    dd3VarArr = dd3VarArr2;
                    u41 u41Var2 = u41Var;
                    long j2 = d;
                    int i7 = i6;
                    dd3VarArr[i7] = new dd3(j2, tm9Var, gi0Var, u41Var2, 0L, tm9Var.c());
                    i6 = i7 + 1;
                    sq8Var2 = sq8Var;
                    d = j2;
                    i5 = 0;
                } else {
                    nv4Var = new arb(((gxf) t41Var.c).n(is4Var2), is4Var2);
                }
            } else {
                if (str == null || (!str.startsWith("video/webm") && !str.startsWith("audio/webm") && !str.startsWith("application/webm") && !str.startsWith("video/x-matroska") && !str.startsWith("audio/x-matroska") && !str.startsWith("application/x-matroska"))) {
                    if (Objects.equals(str, "image/jpeg")) {
                        nv4Var = new um5(1, (byte) 1);
                    } else if (Objects.equals(str, "image/png")) {
                        nv4Var = new gn0((byte) 1);
                    } else {
                        if (z) {
                            i3 = 4;
                        } else {
                            i3 = 0;
                        }
                        tm9Var = tm9Var2;
                        dd3VarArr = dd3VarArr2;
                        nv4Var = new nv4((gxf) t41Var.c, (t41Var.b ? i3 : i3 | 32) | nv4.g(3), null, gk9Var, sq8Var2);
                        is4Var = is4Var2;
                    }
                } else {
                    tm9Var = tm9Var2;
                    is4Var = is4Var2;
                    dd3VarArr = dd3VarArr2;
                    if (!t41Var.b) {
                        i4 = 3;
                    } else {
                        i4 = 1;
                    }
                    nv4Var = new tt6((gxf) t41Var.c, i4);
                }
                u41Var = new u41(nv4Var, i2, is4Var);
                u41 u41Var22 = u41Var;
                long j22 = d;
                int i72 = i6;
                dd3VarArr[i72] = new dd3(j22, tm9Var, gi0Var, u41Var22, 0L, tm9Var.c());
                i6 = i72 + 1;
                sq8Var2 = sq8Var;
                d = j22;
                i5 = 0;
            }
            tm9Var = tm9Var2;
            is4Var = is4Var2;
            dd3VarArr = dd3VarArr2;
            u41Var = new u41(nv4Var, i2, is4Var);
            u41 u41Var222 = u41Var;
            long j222 = d;
            int i722 = i6;
            dd3VarArr[i722] = new dd3(j222, tm9Var, gi0Var, u41Var222, 0L, tm9Var.c());
            i6 = i722 + 1;
            sq8Var2 = sq8Var;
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

    public final dd3 b(int i) {
        dd3[] dd3VarArr = this.h;
        dd3 dd3Var = dd3VarArr[i];
        gi0 b0 = this.b.b0(dd3Var.b.b);
        if (b0 != null && !b0.equals(dd3Var.c)) {
            dd3 dd3Var2 = new dd3(dd3Var.e, dd3Var.b, b0, dd3Var.a, dd3Var.f, dd3Var.d);
            dd3VarArr[i] = dd3Var2;
            return dd3Var2;
        }
        return dd3Var;
    }
}
