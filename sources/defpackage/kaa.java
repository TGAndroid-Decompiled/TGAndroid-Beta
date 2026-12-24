package defpackage;

import java.util.List;
public final class kaa {
    public final byte a;
    public final List b;
    public final wec[] c;
    public final xy4 d;

    public kaa(List list, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = list;
                this.c = new wec[list.size()];
                xy4 xy4Var = new xy4(new ztb(this, (byte) 13));
                this.d = xy4Var;
                xy4Var.o(3);
                return;
            default:
                this.b = list;
                this.c = new wec[list.size()];
                this.d = new xy4(new gh9(this, (byte) 27));
                return;
        }
    }

    public final void a(long j, m88 m88Var) {
        if (m88Var.a() >= 9) {
            int m = m88Var.m();
            int m2 = m88Var.m();
            int A = m88Var.A();
            if (m == 434 && m2 == 1195456820 && A == 3) {
                this.d.a(j, m88Var);
            }
        }
    }

    public final void b(bb4 bb4Var, ljc ljcVar) {
        boolean z;
        boolean z2;
        byte b = this.a;
        List list = this.b;
        wec[] wecVarArr = this.c;
        switch (b) {
            case 0:
                for (int i = 0; i < wecVarArr.length; i++) {
                    ljcVar.a();
                    ljcVar.b();
                    wec r0 = bb4Var.r0(ljcVar.d, 3);
                    is4 is4Var = (is4) list.get(i);
                    String str = is4Var.t;
                    if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    uaf.h(z, "Invalid closed caption MIME type provided: %s", str);
                    String str2 = is4Var.a;
                    if (str2 == null) {
                        ljcVar.b();
                        str2 = ljcVar.e;
                    }
                    hs4 hs4Var = new hs4();
                    hs4Var.a = str2;
                    hs4Var.r = yn7.n("video/mp2t");
                    hs4Var.s = yn7.n(str);
                    hs4Var.e = is4Var.e;
                    hs4Var.d = is4Var.d;
                    hs4Var.S = is4Var.T;
                    hs4Var.v = is4Var.w;
                    m0c.v(hs4Var, r0);
                    wecVarArr[i] = r0;
                }
                return;
            default:
                for (int i2 = 0; i2 < wecVarArr.length; i2++) {
                    ljcVar.a();
                    ljcVar.b();
                    wec r02 = bb4Var.r0(ljcVar.d, 3);
                    is4 is4Var2 = (is4) list.get(i2);
                    String str3 = is4Var2.t;
                    if (!"application/cea-608".equals(str3) && !"application/cea-708".equals(str3)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    uaf.h(z2, "Invalid closed caption MIME type provided: %s", str3);
                    hs4 hs4Var2 = new hs4();
                    ljcVar.b();
                    hs4Var2.a = ljcVar.e;
                    hs4Var2.r = yn7.n("video/mp2t");
                    hs4Var2.s = yn7.n(str3);
                    hs4Var2.e = is4Var2.e;
                    hs4Var2.d = is4Var2.d;
                    hs4Var2.S = is4Var2.T;
                    hs4Var2.v = is4Var2.w;
                    m0c.v(hs4Var2, r02);
                    wecVarArr[i2] = r02;
                }
                return;
        }
    }
}
