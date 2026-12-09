package defpackage;

import java.util.List;
public final class l7a {
    public final byte a;
    public final List b;
    public final jac[] c;
    public final cy4 d;

    public l7a(List list, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = list;
                this.c = new jac[list.size()];
                cy4 cy4Var = new cy4(new j1c(this, (byte) 7));
                this.d = cy4Var;
                cy4Var.o(3);
                return;
            default:
                this.b = list;
                this.c = new jac[list.size()];
                this.d = new cy4(new qj9(this, (byte) 24));
                return;
        }
    }

    public final void a(long j, z58 z58Var) {
        if (z58Var.a() >= 9) {
            int m = z58Var.m();
            int m2 = z58Var.m();
            int A = z58Var.A();
            if (m == 434 && m2 == 1195456820 && A == 3) {
                this.d.a(j, z58Var);
            }
        }
    }

    public final void b(oa4 oa4Var, yec yecVar) {
        boolean z;
        boolean z2;
        byte b = this.a;
        List list = this.b;
        jac[] jacVarArr = this.c;
        switch (b) {
            case 0:
                for (int i = 0; i < jacVarArr.length; i++) {
                    yecVar.a();
                    yecVar.b();
                    jac m0 = oa4Var.m0(yecVar.d, 3);
                    ur4 ur4Var = (ur4) list.get(i);
                    String str = ur4Var.t;
                    if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    p5f.h(z, "Invalid closed caption MIME type provided: %s", str);
                    String str2 = ur4Var.a;
                    if (str2 == null) {
                        yecVar.b();
                        str2 = yecVar.e;
                    }
                    tr4 tr4Var = new tr4();
                    tr4Var.a = str2;
                    tr4Var.r = gm7.n("video/mp2t");
                    tr4Var.s = gm7.n(str);
                    tr4Var.e = ur4Var.e;
                    tr4Var.d = ur4Var.d;
                    tr4Var.S = ur4Var.T;
                    tr4Var.v = ur4Var.w;
                    kwb.v(tr4Var, m0);
                    jacVarArr[i] = m0;
                }
                return;
            default:
                for (int i2 = 0; i2 < jacVarArr.length; i2++) {
                    yecVar.a();
                    yecVar.b();
                    jac m02 = oa4Var.m0(yecVar.d, 3);
                    ur4 ur4Var2 = (ur4) list.get(i2);
                    String str3 = ur4Var2.t;
                    if (!"application/cea-608".equals(str3) && !"application/cea-708".equals(str3)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    p5f.h(z2, "Invalid closed caption MIME type provided: %s", str3);
                    tr4 tr4Var2 = new tr4();
                    yecVar.b();
                    tr4Var2.a = yecVar.e;
                    tr4Var2.r = gm7.n("video/mp2t");
                    tr4Var2.s = gm7.n(str3);
                    tr4Var2.e = ur4Var2.e;
                    tr4Var2.d = ur4Var2.d;
                    tr4Var2.S = ur4Var2.T;
                    tr4Var2.v = ur4Var2.w;
                    kwb.v(tr4Var2, m02);
                    jacVarArr[i2] = m02;
                }
                return;
        }
    }
}
