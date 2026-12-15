package defpackage;

import java.util.List;
public final class n8a {
    public final byte a;
    public final List b;
    public final fcc[] c;
    public final ry4 d;

    public n8a(List list, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = list;
                this.c = new fcc[list.size()];
                ry4 ry4Var = new ry4(new f3c(this, (byte) 7));
                this.d = ry4Var;
                ry4Var.o(3);
                return;
            default:
                this.b = list;
                this.c = new fcc[list.size()];
                this.d = new ry4(new un9(this, (byte) 24));
                return;
        }
    }

    public final void a(long j, t68 t68Var) {
        if (t68Var.a() >= 9) {
            int m = t68Var.m();
            int m2 = t68Var.m();
            int A = t68Var.A();
            if (m == 434 && m2 == 1195456820 && A == 3) {
                this.d.a(j, t68Var);
            }
        }
    }

    public final void b(eb4 eb4Var, vgc vgcVar) {
        boolean z;
        boolean z2;
        byte b = this.a;
        List list = this.b;
        fcc[] fccVarArr = this.c;
        switch (b) {
            case 0:
                for (int i = 0; i < fccVarArr.length; i++) {
                    vgcVar.a();
                    vgcVar.b();
                    fcc m0 = eb4Var.m0(vgcVar.d, 3);
                    is4 is4Var = (is4) list.get(i);
                    String str = is4Var.t;
                    if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    m7f.h(z, "Invalid closed caption MIME type provided: %s", str);
                    String str2 = is4Var.a;
                    if (str2 == null) {
                        vgcVar.b();
                        str2 = vgcVar.e;
                    }
                    hs4 hs4Var = new hs4();
                    hs4Var.a = str2;
                    hs4Var.r = um7.n("video/mp2t");
                    hs4Var.s = um7.n(str);
                    hs4Var.e = is4Var.e;
                    hs4Var.d = is4Var.d;
                    hs4Var.S = is4Var.T;
                    hs4Var.v = is4Var.w;
                    l4c.v(hs4Var, m0);
                    fccVarArr[i] = m0;
                }
                return;
            default:
                for (int i2 = 0; i2 < fccVarArr.length; i2++) {
                    vgcVar.a();
                    vgcVar.b();
                    fcc m02 = eb4Var.m0(vgcVar.d, 3);
                    is4 is4Var2 = (is4) list.get(i2);
                    String str3 = is4Var2.t;
                    if (!"application/cea-608".equals(str3) && !"application/cea-708".equals(str3)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    m7f.h(z2, "Invalid closed caption MIME type provided: %s", str3);
                    hs4 hs4Var2 = new hs4();
                    vgcVar.b();
                    hs4Var2.a = vgcVar.e;
                    hs4Var2.r = um7.n("video/mp2t");
                    hs4Var2.s = um7.n(str3);
                    hs4Var2.e = is4Var2.e;
                    hs4Var2.d = is4Var2.d;
                    hs4Var2.S = is4Var2.T;
                    hs4Var2.v = is4Var2.w;
                    l4c.v(hs4Var2, m02);
                    fccVarArr[i2] = m02;
                }
                return;
        }
    }
}
