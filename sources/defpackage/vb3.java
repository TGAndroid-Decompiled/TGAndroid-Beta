package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;
public final class vb3 {
    public final wd6 a;
    public final sda b;
    public final int[] c;
    public final int d;
    public final n83 e;
    public final long f;
    public final vk8 g;
    public final tb3[] h;
    public k84 i;
    public f73 j;
    public int k;
    public uh0 l;
    public boolean m;

    public vb3(z31 z31Var, wd6 wd6Var, f73 f73Var, sda sdaVar, int i, int[] iArr, k84 k84Var, int i2, n83 n83Var, long j, boolean z, de9 de9Var, vk8 vk8Var) {
        int i3;
        pg9 pg9Var;
        tb3[] tb3VarArr;
        k94 ft4Var;
        jq4 jq4Var;
        int i4;
        a41 a41Var;
        this.a = wd6Var;
        this.j = f73Var;
        this.b = sdaVar;
        this.c = iArr;
        this.i = k84Var;
        this.d = i2;
        this.e = n83Var;
        this.k = i;
        this.f = j;
        vk8 vk8Var2 = vk8Var;
        this.g = vk8Var2;
        long d = f73Var.d(i);
        ArrayList a = a();
        this.h = new tb3[k84Var.length()];
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.h.length) {
            pg9 pg9Var2 = (pg9) a.get(k84Var.j(i6));
            hh0 F = sdaVar.F(pg9Var2.b);
            tb3[] tb3VarArr2 = this.h;
            hh0 hh0Var = F == null ? (hh0) pg9Var2.b.get(i5) : F;
            jq4 jq4Var2 = pg9Var2.a;
            String str = jq4Var2.s;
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
                    vk8Var2 = vk8Var;
                    d = j2;
                    i5 = 0;
                } else {
                    ft4Var = new qjb(((mof) z31Var.c).v(jq4Var2), jq4Var2);
                }
            } else {
                if (str == null || (!str.startsWith("video/webm") && !str.startsWith("audio/webm") && !str.startsWith("application/webm") && !str.startsWith("video/x-matroska") && !str.startsWith("audio/x-matroska") && !str.startsWith("application/x-matroska"))) {
                    if (Objects.equals(str, "image/jpeg")) {
                        ft4Var = new wi5(1, (byte) 1);
                    } else if (Objects.equals(str, "image/png")) {
                        ft4Var = new km0((byte) 1);
                    } else {
                        if (z) {
                            i3 = 4;
                        } else {
                            i3 = 0;
                        }
                        pg9Var = pg9Var2;
                        tb3VarArr = tb3VarArr2;
                        ft4Var = new ft4((mof) z31Var.c, (z31Var.b ? i3 : i3 | 32) | ft4.g(3), null, de9Var, vk8Var2);
                        jq4Var = jq4Var2;
                    }
                } else {
                    pg9Var = pg9Var2;
                    jq4Var = jq4Var2;
                    tb3VarArr = tb3VarArr2;
                    if (!z31Var.b) {
                        i4 = 3;
                    } else {
                        i4 = 1;
                    }
                    ft4Var = new ap6((mof) z31Var.c, i4);
                }
                a41Var = new a41(ft4Var, i2, jq4Var);
                a41 a41Var22 = a41Var;
                long j22 = d;
                int i72 = i6;
                tb3VarArr[i72] = new tb3(j22, pg9Var, hh0Var, a41Var22, 0L, pg9Var.b());
                i6 = i72 + 1;
                vk8Var2 = vk8Var;
                d = j22;
                i5 = 0;
            }
            pg9Var = pg9Var2;
            jq4Var = jq4Var2;
            tb3VarArr = tb3VarArr2;
            a41Var = new a41(ft4Var, i2, jq4Var);
            a41 a41Var222 = a41Var;
            long j222 = d;
            int i722 = i6;
            tb3VarArr[i722] = new tb3(j222, pg9Var, hh0Var, a41Var222, 0L, pg9Var.b());
            i6 = i722 + 1;
            vk8Var2 = vk8Var;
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
