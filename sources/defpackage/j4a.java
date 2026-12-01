package defpackage;

import java.util.List;
public final class j4a {
    public final byte a;
    public final List b;
    public final c7c[] c;
    public final ow4 d;

    public j4a(List list, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = list;
                this.c = new c7c[list.size()];
                ow4 ow4Var = new ow4(new lyb(this, (byte) 6));
                this.d = ow4Var;
                ow4Var.o(3);
                return;
            default:
                this.b = list;
                this.c = new c7c[list.size()];
                this.d = new ow4(new tj9(this, (byte) 23));
                return;
        }
    }

    public final void a(long j, n28 n28Var) {
        if (n28Var.a() >= 9) {
            int m = n28Var.m();
            int m2 = n28Var.m();
            int A = n28Var.A();
            if (m == 434 && m2 == 1195456820 && A == 3) {
                this.d.a(j, n28Var);
            }
        }
    }

    public final void b(m94 m94Var, qbc qbcVar) {
        boolean z;
        boolean z2;
        byte b = this.a;
        List list = this.b;
        c7c[] c7cVarArr = this.c;
        switch (b) {
            case 0:
                for (int i = 0; i < c7cVarArr.length; i++) {
                    qbcVar.a();
                    qbcVar.b();
                    c7c c0 = m94Var.c0(qbcVar.d, 3);
                    jq4 jq4Var = (jq4) list.get(i);
                    String str = jq4Var.t;
                    if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    y1f.h(z, "Invalid closed caption MIME type provided: %s", str);
                    String str2 = jq4Var.a;
                    if (str2 == null) {
                        qbcVar.b();
                        str2 = qbcVar.e;
                    }
                    iq4 iq4Var = new iq4();
                    iq4Var.a = str2;
                    iq4Var.r = pj7.n("video/mp2t");
                    iq4Var.s = pj7.n(str);
                    iq4Var.e = jq4Var.e;
                    iq4Var.d = jq4Var.d;
                    iq4Var.S = jq4Var.T;
                    iq4Var.v = jq4Var.w;
                    psb.w(iq4Var, c0);
                    c7cVarArr[i] = c0;
                }
                return;
            default:
                for (int i2 = 0; i2 < c7cVarArr.length; i2++) {
                    qbcVar.a();
                    qbcVar.b();
                    c7c c02 = m94Var.c0(qbcVar.d, 3);
                    jq4 jq4Var2 = (jq4) list.get(i2);
                    String str3 = jq4Var2.t;
                    if (!"application/cea-608".equals(str3) && !"application/cea-708".equals(str3)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    y1f.h(z2, "Invalid closed caption MIME type provided: %s", str3);
                    iq4 iq4Var2 = new iq4();
                    qbcVar.b();
                    iq4Var2.a = qbcVar.e;
                    iq4Var2.r = pj7.n("video/mp2t");
                    iq4Var2.s = pj7.n(str3);
                    iq4Var2.e = jq4Var2.e;
                    iq4Var2.d = jq4Var2.d;
                    iq4Var2.S = jq4Var2.T;
                    iq4Var2.v = jq4Var2.w;
                    psb.w(iq4Var2, c02);
                    c7cVarArr[i2] = c02;
                }
                return;
        }
    }
}
