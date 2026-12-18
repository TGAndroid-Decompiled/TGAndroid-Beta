package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;
public final class af3 {
    public final qm6 a;
    public final zpa b;
    public final int[] c;
    public final int d;
    public final ib3 e;
    public final long f;
    public final tv8 g;
    public final ye3[] h;
    public id4 i;
    public aa3 j;
    public int k;
    public fj0 l;
    public boolean m;

    public af3(n51 n51Var, qm6 qm6Var, aa3 aa3Var, zpa zpaVar, int i, int[] iArr, id4 id4Var, int i2, ib3 ib3Var, long j, boolean z, hp9 hp9Var, tv8 tv8Var) {
        int i3;
        vr9 vr9Var;
        ye3[] ye3VarArr;
        pe4 iz4Var;
        ew4 ew4Var;
        int i4;
        o51 o51Var;
        this.a = qm6Var;
        this.j = aa3Var;
        this.b = zpaVar;
        this.c = iArr;
        this.i = id4Var;
        this.d = i2;
        this.e = ib3Var;
        this.k = i;
        this.f = j;
        tv8 tv8Var2 = tv8Var;
        this.g = tv8Var2;
        long d = aa3Var.d(i);
        ArrayList a = a();
        this.h = new ye3[id4Var.length()];
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.h.length) {
            vr9 vr9Var2 = (vr9) a.get(id4Var.j(i6));
            si0 b0 = zpaVar.b0(vr9Var2.b);
            ye3[] ye3VarArr2 = this.h;
            si0 si0Var = b0 == null ? (si0) vr9Var2.b.get(i5) : b0;
            ew4 ew4Var2 = vr9Var2.a;
            String str = ew4Var2.s;
            if (ns7.l(str)) {
                if (!n51Var.b) {
                    o51Var = null;
                    vr9Var = vr9Var2;
                    ye3VarArr = ye3VarArr2;
                    o51 o51Var2 = o51Var;
                    long j2 = d;
                    int i7 = i6;
                    ye3VarArr[i7] = new ye3(j2, vr9Var, si0Var, o51Var2, 0L, vr9Var.b());
                    i6 = i7 + 1;
                    tv8Var2 = tv8Var;
                    d = j2;
                    i5 = 0;
                } else {
                    iz4Var = new twb(((jsf) n51Var.c).M(ew4Var2), ew4Var2);
                }
            } else {
                if (str == null || (!str.startsWith("video/webm") && !str.startsWith("audio/webm") && !str.startsWith("application/webm") && !str.startsWith("video/x-matroska") && !str.startsWith("audio/x-matroska") && !str.startsWith("application/x-matroska"))) {
                    if (Objects.equals(str, "image/jpeg")) {
                        iz4Var = new br5(1, (byte) 1);
                    } else if (Objects.equals(str, "image/png")) {
                        iz4Var = new zn0((byte) 1);
                    } else {
                        if (z) {
                            i3 = 4;
                        } else {
                            i3 = 0;
                        }
                        vr9Var = vr9Var2;
                        ye3VarArr = ye3VarArr2;
                        iz4Var = new iz4((jsf) n51Var.c, (n51Var.b ? i3 : i3 | 32) | iz4.g(3), null, hp9Var, tv8Var2);
                        ew4Var = ew4Var2;
                    }
                } else {
                    vr9Var = vr9Var2;
                    ew4Var = ew4Var2;
                    ye3VarArr = ye3VarArr2;
                    if (!n51Var.b) {
                        i4 = 3;
                    } else {
                        i4 = 1;
                    }
                    iz4Var = new ly6((jsf) n51Var.c, i4);
                }
                o51Var = new o51(iz4Var, i2, ew4Var);
                o51 o51Var22 = o51Var;
                long j22 = d;
                int i72 = i6;
                ye3VarArr[i72] = new ye3(j22, vr9Var, si0Var, o51Var22, 0L, vr9Var.b());
                i6 = i72 + 1;
                tv8Var2 = tv8Var;
                d = j22;
                i5 = 0;
            }
            vr9Var = vr9Var2;
            ew4Var = ew4Var2;
            ye3VarArr = ye3VarArr2;
            o51Var = new o51(iz4Var, i2, ew4Var);
            o51 o51Var222 = o51Var;
            long j222 = d;
            int i722 = i6;
            ye3VarArr[i722] = new ye3(j222, vr9Var, si0Var, o51Var222, 0L, vr9Var.b());
            i6 = i722 + 1;
            tv8Var2 = tv8Var;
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

    public final ye3 b(int i) {
        ye3[] ye3VarArr = this.h;
        ye3 ye3Var = ye3VarArr[i];
        si0 b0 = this.b.b0(ye3Var.b.b);
        if (b0 != null && !b0.equals(ye3Var.c)) {
            ye3 ye3Var2 = new ye3(ye3Var.e, ye3Var.b, b0, ye3Var.a, ye3Var.f, ye3Var.d);
            ye3VarArr[i] = ye3Var2;
            return ye3Var2;
        }
        return ye3Var;
    }
}
