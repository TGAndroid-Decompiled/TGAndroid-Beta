package defpackage;

import java.util.List;
public final class r9a {
    public final byte a;
    public final List b;
    public final e0f[] c;
    public final tz4 d;

    public r9a(List list, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = list;
                this.c = new e0f[list.size()];
                tz4 tz4Var = new tz4(new tlb(this, (byte) 22));
                this.d = tz4Var;
                tz4Var.o(3);
                return;
            default:
                this.b = list;
                this.c = new e0f[list.size()];
                this.d = new tz4(new w6a(this, (byte) 2));
                return;
        }
    }

    public final void a(long j, r88 r88Var) {
        if (r88Var.a() >= 9) {
            int m = r88Var.m();
            int m2 = r88Var.m();
            int A = r88Var.A();
            if (m == 434 && m2 == 1195456820 && A == 3) {
                this.d.a(j, r88Var);
            }
        }
    }

    public final void b(zb4 zb4Var, g5f g5fVar) {
        boolean z;
        boolean z2;
        byte b = this.a;
        List list = this.b;
        e0f[] e0fVarArr = this.c;
        switch (b) {
            case 0:
                for (int i = 0; i < e0fVarArr.length; i++) {
                    g5fVar.a();
                    g5fVar.b();
                    e0f Z0 = zb4Var.Z0(g5fVar.d, 3);
                    et4 et4Var = (et4) list.get(i);
                    String str = et4Var.t;
                    if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    wyh.h(z, "Invalid closed caption MIME type provided: %s", str);
                    String str2 = et4Var.a;
                    if (str2 == null) {
                        g5fVar.b();
                        str2 = g5fVar.e;
                    }
                    dt4 dt4Var = new dt4();
                    dt4Var.a = str2;
                    dt4Var.r = xn7.n("video/mp2t");
                    dt4Var.s = xn7.n(str);
                    dt4Var.e = et4Var.e;
                    dt4Var.d = et4Var.d;
                    dt4Var.S = et4Var.T;
                    dt4Var.v = et4Var.w;
                    mob.u(dt4Var, Z0);
                    e0fVarArr[i] = Z0;
                }
                return;
            default:
                for (int i2 = 0; i2 < e0fVarArr.length; i2++) {
                    g5fVar.a();
                    g5fVar.b();
                    e0f Z02 = zb4Var.Z0(g5fVar.d, 3);
                    et4 et4Var2 = (et4) list.get(i2);
                    String str3 = et4Var2.t;
                    if (!"application/cea-608".equals(str3) && !"application/cea-708".equals(str3)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    wyh.h(z2, "Invalid closed caption MIME type provided: %s", str3);
                    dt4 dt4Var2 = new dt4();
                    g5fVar.b();
                    dt4Var2.a = g5fVar.e;
                    dt4Var2.r = xn7.n("video/mp2t");
                    dt4Var2.s = xn7.n(str3);
                    dt4Var2.e = et4Var2.e;
                    dt4Var2.d = et4Var2.d;
                    dt4Var2.S = et4Var2.T;
                    dt4Var2.v = et4Var2.w;
                    mob.u(dt4Var2, Z02);
                    e0fVarArr[i2] = Z02;
                }
                return;
        }
    }
}
