package defpackage;

import java.util.List;
public final class rha {
    public final byte a;
    public final List b;
    public final z5e[] c;
    public final t35 d;

    public rha(List list, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = list;
                this.c = new z5e[list.size()];
                t35 t35Var = new t35(new ryb(this, (byte) 19));
                this.d = t35Var;
                t35Var.o(3);
                return;
            default:
                this.b = list;
                this.c = new z5e[list.size()];
                this.d = new t35(new qha(this, (byte) 0));
                return;
        }
    }

    public final void a(long j, te8 te8Var) {
        if (te8Var.a() >= 9) {
            int m = te8Var.m();
            int m2 = te8Var.m();
            int A = te8Var.A();
            if (m == 434 && m2 == 1195456820 && A == 3) {
                this.d.a(j, te8Var);
            }
        }
    }

    public final void b(of4 of4Var, vae vaeVar) {
        boolean z;
        boolean z2;
        byte b = this.a;
        List list = this.b;
        z5e[] z5eVarArr = this.c;
        switch (b) {
            case 0:
                for (int i = 0; i < z5eVarArr.length; i++) {
                    vaeVar.a();
                    vaeVar.b();
                    z5e E0 = of4Var.E0(vaeVar.d, 3);
                    cx4 cx4Var = (cx4) list.get(i);
                    String str = cx4Var.t;
                    if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    i4h.h(z, "Invalid closed caption MIME type provided: %s", str);
                    String str2 = cx4Var.a;
                    if (str2 == null) {
                        vaeVar.b();
                        str2 = vaeVar.e;
                    }
                    bx4 bx4Var = new bx4();
                    bx4Var.a = str2;
                    bx4Var.r = vt7.n("video/mp2t");
                    bx4Var.s = vt7.n(str);
                    bx4Var.e = cx4Var.e;
                    bx4Var.d = cx4Var.d;
                    bx4Var.S = cx4Var.T;
                    bx4Var.v = cx4Var.w;
                    ayb.t(bx4Var, E0);
                    z5eVarArr[i] = E0;
                }
                return;
            default:
                for (int i2 = 0; i2 < z5eVarArr.length; i2++) {
                    vaeVar.a();
                    vaeVar.b();
                    z5e E02 = of4Var.E0(vaeVar.d, 3);
                    cx4 cx4Var2 = (cx4) list.get(i2);
                    String str3 = cx4Var2.t;
                    if (!"application/cea-608".equals(str3) && !"application/cea-708".equals(str3)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    i4h.h(z2, "Invalid closed caption MIME type provided: %s", str3);
                    bx4 bx4Var2 = new bx4();
                    vaeVar.b();
                    bx4Var2.a = vaeVar.e;
                    bx4Var2.r = vt7.n("video/mp2t");
                    bx4Var2.s = vt7.n(str3);
                    bx4Var2.e = cx4Var2.e;
                    bx4Var2.d = cx4Var2.d;
                    bx4Var2.S = cx4Var2.T;
                    bx4Var2.v = cx4Var2.w;
                    ayb.t(bx4Var2, E02);
                    z5eVarArr[i2] = E02;
                }
                return;
        }
    }
}
