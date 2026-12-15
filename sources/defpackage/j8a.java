package defpackage;

import java.util.List;
public final class j8a {
    public final byte a;
    public final List b;
    public final wbc[] c;
    public final oy4 d;

    public j8a(List list, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = list;
                this.c = new wbc[list.size()];
                oy4 oy4Var = new oy4(new v2c(this, (byte) 7));
                this.d = oy4Var;
                oy4Var.o(3);
                return;
            default:
                this.b = list;
                this.c = new wbc[list.size()];
                this.d = new oy4(new qn9(this, (byte) 24));
                return;
        }
    }

    public final void a(long j, p68 p68Var) {
        if (p68Var.a() >= 9) {
            int m = p68Var.m();
            int m2 = p68Var.m();
            int A = p68Var.A();
            if (m == 434 && m2 == 1195456820 && A == 3) {
                this.d.a(j, p68Var);
            }
        }
    }

    public final void b(bb4 bb4Var, mgc mgcVar) {
        boolean z;
        boolean z2;
        byte b = this.a;
        List list = this.b;
        wbc[] wbcVarArr = this.c;
        switch (b) {
            case 0:
                for (int i = 0; i < wbcVarArr.length; i++) {
                    mgcVar.a();
                    mgcVar.b();
                    wbc m0 = bb4Var.m0(mgcVar.d, 3);
                    fs4 fs4Var = (fs4) list.get(i);
                    String str = fs4Var.t;
                    if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    a7f.h(z, "Invalid closed caption MIME type provided: %s", str);
                    String str2 = fs4Var.a;
                    if (str2 == null) {
                        mgcVar.b();
                        str2 = mgcVar.e;
                    }
                    es4 es4Var = new es4();
                    es4Var.a = str2;
                    es4Var.r = qm7.n("video/mp2t");
                    es4Var.s = qm7.n(str);
                    es4Var.e = fs4Var.e;
                    es4Var.d = fs4Var.d;
                    es4Var.S = fs4Var.T;
                    es4Var.v = fs4Var.w;
                    c4c.v(es4Var, m0);
                    wbcVarArr[i] = m0;
                }
                return;
            default:
                for (int i2 = 0; i2 < wbcVarArr.length; i2++) {
                    mgcVar.a();
                    mgcVar.b();
                    wbc m02 = bb4Var.m0(mgcVar.d, 3);
                    fs4 fs4Var2 = (fs4) list.get(i2);
                    String str3 = fs4Var2.t;
                    if (!"application/cea-608".equals(str3) && !"application/cea-708".equals(str3)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    a7f.h(z2, "Invalid closed caption MIME type provided: %s", str3);
                    es4 es4Var2 = new es4();
                    mgcVar.b();
                    es4Var2.a = mgcVar.e;
                    es4Var2.r = qm7.n("video/mp2t");
                    es4Var2.s = qm7.n(str3);
                    es4Var2.e = fs4Var2.e;
                    es4Var2.d = fs4Var2.d;
                    es4Var2.S = fs4Var2.T;
                    es4Var2.v = fs4Var2.w;
                    c4c.v(es4Var2, m02);
                    wbcVarArr[i2] = m02;
                }
                return;
        }
    }
}
