package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;
public final class dg3 {
    public final zn6 a;
    public final qra b;
    public final int[] c;
    public final int d;
    public final mc3 e;
    public final long f;
    public final gx8 g;
    public final bg3[] h;
    public ne4 i;
    public eb3 j;
    public int k;
    public fk0 l;
    public boolean m;

    public dg3(n61 n61Var, zn6 zn6Var, eb3 eb3Var, qra qraVar, int i, int[] iArr, ne4 ne4Var, int i2, mc3 mc3Var, long j, boolean z, zq9 zq9Var, gx8 gx8Var) {
        int i3;
        nt9 nt9Var;
        bg3[] bg3VarArr;
        tf4 n05Var;
        ix4 ix4Var;
        int i4;
        o61 o61Var;
        this.a = zn6Var;
        this.j = eb3Var;
        this.b = qraVar;
        this.c = iArr;
        this.i = ne4Var;
        this.d = i2;
        this.e = mc3Var;
        this.k = i;
        this.f = j;
        gx8 gx8Var2 = gx8Var;
        this.g = gx8Var2;
        long d = eb3Var.d(i);
        ArrayList a = a();
        this.h = new bg3[ne4Var.length()];
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.h.length) {
            nt9 nt9Var2 = (nt9) a.get(ne4Var.j(i6));
            sj0 b0 = qraVar.b0(nt9Var2.b);
            bg3[] bg3VarArr2 = this.h;
            sj0 sj0Var = b0 == null ? (sj0) nt9Var2.b.get(i5) : b0;
            ix4 ix4Var2 = nt9Var2.a;
            String str = ix4Var2.s;
            if (zt7.l(str)) {
                if (!n61Var.b) {
                    o61Var = null;
                    nt9Var = nt9Var2;
                    bg3VarArr = bg3VarArr2;
                    o61 o61Var2 = o61Var;
                    long j2 = d;
                    int i7 = i6;
                    bg3VarArr[i7] = new bg3(j2, nt9Var, sj0Var, o61Var2, 0L, nt9Var.b());
                    i6 = i7 + 1;
                    gx8Var2 = gx8Var;
                    d = j2;
                    i5 = 0;
                } else {
                    n05Var = new uyb(((wuf) n61Var.c).M(ix4Var2), ix4Var2);
                }
            } else {
                if (str == null || (!str.startsWith("video/webm") && !str.startsWith("audio/webm") && !str.startsWith("application/webm") && !str.startsWith("video/x-matroska") && !str.startsWith("audio/x-matroska") && !str.startsWith("application/x-matroska"))) {
                    if (Objects.equals(str, "image/jpeg")) {
                        n05Var = new is5(1, (byte) 1);
                    } else if (Objects.equals(str, "image/png")) {
                        n05Var = new zo0((byte) 1);
                    } else {
                        if (z) {
                            i3 = 4;
                        } else {
                            i3 = 0;
                        }
                        nt9Var = nt9Var2;
                        bg3VarArr = bg3VarArr2;
                        n05Var = new n05((wuf) n61Var.c, (n61Var.b ? i3 : i3 | 32) | n05.g(3), null, zq9Var, gx8Var2);
                        ix4Var = ix4Var2;
                    }
                } else {
                    nt9Var = nt9Var2;
                    ix4Var = ix4Var2;
                    bg3VarArr = bg3VarArr2;
                    if (!n61Var.b) {
                        i4 = 3;
                    } else {
                        i4 = 1;
                    }
                    n05Var = new wz6((wuf) n61Var.c, i4);
                }
                o61Var = new o61(n05Var, i2, ix4Var);
                o61 o61Var22 = o61Var;
                long j22 = d;
                int i72 = i6;
                bg3VarArr[i72] = new bg3(j22, nt9Var, sj0Var, o61Var22, 0L, nt9Var.b());
                i6 = i72 + 1;
                gx8Var2 = gx8Var;
                d = j22;
                i5 = 0;
            }
            nt9Var = nt9Var2;
            ix4Var = ix4Var2;
            bg3VarArr = bg3VarArr2;
            o61Var = new o61(n05Var, i2, ix4Var);
            o61 o61Var222 = o61Var;
            long j222 = d;
            int i722 = i6;
            bg3VarArr[i722] = new bg3(j222, nt9Var, sj0Var, o61Var222, 0L, nt9Var.b());
            i6 = i722 + 1;
            gx8Var2 = gx8Var;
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

    public final bg3 b(int i) {
        bg3[] bg3VarArr = this.h;
        bg3 bg3Var = bg3VarArr[i];
        sj0 b0 = this.b.b0(bg3Var.b.b);
        if (b0 != null && !b0.equals(bg3Var.c)) {
            bg3 bg3Var2 = new bg3(bg3Var.e, bg3Var.b, b0, bg3Var.a, bg3Var.f, bg3Var.d);
            bg3VarArr[i] = bg3Var2;
            return bg3Var2;
        }
        return bg3Var;
    }
}
