package defpackage;

import java.util.List;
public final class m8a {
    public final byte a;
    public final List b;
    public final dcc[] c;
    public final qy4 d;

    public m8a(List list, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = list;
                this.c = new dcc[list.size()];
                qy4 qy4Var = new qy4(new d3c(this, (byte) 7));
                this.d = qy4Var;
                qy4Var.o(3);
                return;
            default:
                this.b = list;
                this.c = new dcc[list.size()];
                this.d = new qy4(new tn9(this, (byte) 24));
                return;
        }
    }

    public final void a(long j, s68 s68Var) {
        if (s68Var.a() >= 9) {
            int m = s68Var.m();
            int m2 = s68Var.m();
            int A = s68Var.A();
            if (m == 434 && m2 == 1195456820 && A == 3) {
                this.d.a(j, s68Var);
            }
        }
    }

    public final void b(db4 db4Var, tgc tgcVar) {
        boolean z;
        boolean z2;
        byte b = this.a;
        List list = this.b;
        dcc[] dccVarArr = this.c;
        switch (b) {
            case 0:
                for (int i = 0; i < dccVarArr.length; i++) {
                    tgcVar.a();
                    tgcVar.b();
                    dcc m0 = db4Var.m0(tgcVar.d, 3);
                    hs4 hs4Var = (hs4) list.get(i);
                    String str = hs4Var.t;
                    if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    k7f.h(z, "Invalid closed caption MIME type provided: %s", str);
                    String str2 = hs4Var.a;
                    if (str2 == null) {
                        tgcVar.b();
                        str2 = tgcVar.e;
                    }
                    gs4 gs4Var = new gs4();
                    gs4Var.a = str2;
                    gs4Var.r = tm7.n("video/mp2t");
                    gs4Var.s = tm7.n(str);
                    gs4Var.e = hs4Var.e;
                    gs4Var.d = hs4Var.d;
                    gs4Var.S = hs4Var.T;
                    gs4Var.v = hs4Var.w;
                    j4c.v(gs4Var, m0);
                    dccVarArr[i] = m0;
                }
                return;
            default:
                for (int i2 = 0; i2 < dccVarArr.length; i2++) {
                    tgcVar.a();
                    tgcVar.b();
                    dcc m02 = db4Var.m0(tgcVar.d, 3);
                    hs4 hs4Var2 = (hs4) list.get(i2);
                    String str3 = hs4Var2.t;
                    if (!"application/cea-608".equals(str3) && !"application/cea-708".equals(str3)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    k7f.h(z2, "Invalid closed caption MIME type provided: %s", str3);
                    gs4 gs4Var2 = new gs4();
                    tgcVar.b();
                    gs4Var2.a = tgcVar.e;
                    gs4Var2.r = tm7.n("video/mp2t");
                    gs4Var2.s = tm7.n(str3);
                    gs4Var2.e = hs4Var2.e;
                    gs4Var2.d = hs4Var2.d;
                    gs4Var2.S = hs4Var2.T;
                    gs4Var2.v = hs4Var2.w;
                    j4c.v(gs4Var2, m02);
                    dccVarArr[i2] = m02;
                }
                return;
        }
    }
}
