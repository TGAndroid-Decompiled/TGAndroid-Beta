package defpackage;

import java.util.List;
public final class p8a {
    public final byte a;
    public final List b;
    public final hcc[] c;
    public final ty4 d;

    public p8a(List list, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = list;
                this.c = new hcc[list.size()];
                ty4 ty4Var = new ty4(new h3c(this, (byte) 7));
                this.d = ty4Var;
                ty4Var.o(3);
                return;
            default:
                this.b = list;
                this.c = new hcc[list.size()];
                this.d = new ty4(new wn9(this, (byte) 24));
                return;
        }
    }

    public final void a(long j, v68 v68Var) {
        if (v68Var.a() >= 9) {
            int m = v68Var.m();
            int m2 = v68Var.m();
            int A = v68Var.A();
            if (m == 434 && m2 == 1195456820 && A == 3) {
                this.d.a(j, v68Var);
            }
        }
    }

    public final void b(eb4 eb4Var, xgc xgcVar) {
        boolean z;
        boolean z2;
        byte b = this.a;
        List list = this.b;
        hcc[] hccVarArr = this.c;
        switch (b) {
            case 0:
                for (int i = 0; i < hccVarArr.length; i++) {
                    xgcVar.a();
                    xgcVar.b();
                    hcc m0 = eb4Var.m0(xgcVar.d, 3);
                    is4 is4Var = (is4) list.get(i);
                    String str = is4Var.t;
                    if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    o7f.h(z, "Invalid closed caption MIME type provided: %s", str);
                    String str2 = is4Var.a;
                    if (str2 == null) {
                        xgcVar.b();
                        str2 = xgcVar.e;
                    }
                    hs4 hs4Var = new hs4();
                    hs4Var.a = str2;
                    hs4Var.r = wm7.n("video/mp2t");
                    hs4Var.s = wm7.n(str);
                    hs4Var.e = is4Var.e;
                    hs4Var.d = is4Var.d;
                    hs4Var.S = is4Var.T;
                    hs4Var.v = is4Var.w;
                    n4c.v(hs4Var, m0);
                    hccVarArr[i] = m0;
                }
                return;
            default:
                for (int i2 = 0; i2 < hccVarArr.length; i2++) {
                    xgcVar.a();
                    xgcVar.b();
                    hcc m02 = eb4Var.m0(xgcVar.d, 3);
                    is4 is4Var2 = (is4) list.get(i2);
                    String str3 = is4Var2.t;
                    if (!"application/cea-608".equals(str3) && !"application/cea-708".equals(str3)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    o7f.h(z2, "Invalid closed caption MIME type provided: %s", str3);
                    hs4 hs4Var2 = new hs4();
                    xgcVar.b();
                    hs4Var2.a = xgcVar.e;
                    hs4Var2.r = wm7.n("video/mp2t");
                    hs4Var2.s = wm7.n(str3);
                    hs4Var2.e = is4Var2.e;
                    hs4Var2.d = is4Var2.d;
                    hs4Var2.S = is4Var2.T;
                    hs4Var2.v = is4Var2.w;
                    n4c.v(hs4Var2, m02);
                    hccVarArr[i2] = m02;
                }
                return;
        }
    }
}
