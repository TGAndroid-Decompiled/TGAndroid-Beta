package defpackage;

import java.util.List;
public final class jga {
    public final byte a;
    public final List b;
    public final rkc[] c;
    public final u25 d;

    public jga(List list, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = list;
                this.c = new rkc[list.size()];
                u25 u25Var = new u25(new t6c(this, (byte) 13));
                this.d = u25Var;
                u25Var.o(3);
                return;
            default:
                this.b = list;
                this.c = new rkc[list.size()];
                this.d = new u25(new dp9(this, (byte) 26));
                return;
        }
    }

    public final void a(long j, jd8 jd8Var) {
        if (jd8Var.a() >= 9) {
            int m = jd8Var.m();
            int m2 = jd8Var.m();
            int A = jd8Var.A();
            if (m == 434 && m2 == 1195456820 && A == 3) {
                this.d.a(j, jd8Var);
            }
        }
    }

    public final void b(re4 re4Var, mpc mpcVar) {
        boolean z;
        boolean z2;
        byte b = this.a;
        List list = this.b;
        rkc[] rkcVarArr = this.c;
        switch (b) {
            case 0:
                for (int i = 0; i < rkcVarArr.length; i++) {
                    mpcVar.a();
                    mpcVar.b();
                    rkc I1 = re4Var.I1(mpcVar.d, 3);
                    ew4 ew4Var = (ew4) list.get(i);
                    String str = ew4Var.t;
                    if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    nif.h(z, "Invalid closed caption MIME type provided: %s", str);
                    String str2 = ew4Var.a;
                    if (str2 == null) {
                        mpcVar.b();
                        str2 = mpcVar.e;
                    }
                    dw4 dw4Var = new dw4();
                    dw4Var.a = str2;
                    dw4Var.r = ns7.n("video/mp2t");
                    dw4Var.s = ns7.n(str);
                    dw4Var.e = ew4Var.e;
                    dw4Var.d = ew4Var.d;
                    dw4Var.S = ew4Var.T;
                    dw4Var.v = ew4Var.w;
                    cyb.t(dw4Var, I1);
                    rkcVarArr[i] = I1;
                }
                return;
            default:
                for (int i2 = 0; i2 < rkcVarArr.length; i2++) {
                    mpcVar.a();
                    mpcVar.b();
                    rkc I12 = re4Var.I1(mpcVar.d, 3);
                    ew4 ew4Var2 = (ew4) list.get(i2);
                    String str3 = ew4Var2.t;
                    if (!"application/cea-608".equals(str3) && !"application/cea-708".equals(str3)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    nif.h(z2, "Invalid closed caption MIME type provided: %s", str3);
                    dw4 dw4Var2 = new dw4();
                    mpcVar.b();
                    dw4Var2.a = mpcVar.e;
                    dw4Var2.r = ns7.n("video/mp2t");
                    dw4Var2.s = ns7.n(str3);
                    dw4Var2.e = ew4Var2.e;
                    dw4Var2.d = ew4Var2.d;
                    dw4Var2.S = ew4Var2.T;
                    dw4Var2.v = ew4Var2.w;
                    cyb.t(dw4Var2, I12);
                    rkcVarArr[i2] = I12;
                }
                return;
        }
    }
}
