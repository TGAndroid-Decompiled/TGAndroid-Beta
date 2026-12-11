package defpackage;

import java.util.List;
public final class f7a {
    public final byte a;
    public final List b;
    public final dac[] c;
    public final ay4 d;

    public f7a(List list, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = list;
                this.c = new dac[list.size()];
                ay4 ay4Var = new ay4(new cyb(this, (byte) 8));
                this.d = ay4Var;
                ay4Var.o(3);
                return;
            default:
                this.b = list;
                this.c = new dac[list.size()];
                this.d = new ay4(new hj9(this, (byte) 25));
                return;
        }
    }

    public final void a(long j, o58 o58Var) {
        if (o58Var.a() >= 9) {
            int m = o58Var.m();
            int m2 = o58Var.m();
            int A = o58Var.A();
            if (m == 434 && m2 == 1195456820 && A == 3) {
                this.d.a(j, o58Var);
            }
        }
    }

    public final void b(na4 na4Var, tec tecVar) {
        boolean z;
        boolean z2;
        byte b = this.a;
        List list = this.b;
        dac[] dacVarArr = this.c;
        switch (b) {
            case 0:
                for (int i = 0; i < dacVarArr.length; i++) {
                    tecVar.a();
                    tecVar.b();
                    dac o0 = na4Var.o0(tecVar.d, 3);
                    sr4 sr4Var = (sr4) list.get(i);
                    String str = sr4Var.t;
                    if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    g5f.h(z, "Invalid closed caption MIME type provided: %s", str);
                    String str2 = sr4Var.a;
                    if (str2 == null) {
                        tecVar.b();
                        str2 = tecVar.e;
                    }
                    rr4 rr4Var = new rr4();
                    rr4Var.a = str2;
                    rr4Var.r = tl7.n("video/mp2t");
                    rr4Var.s = tl7.n(str);
                    rr4Var.e = sr4Var.e;
                    rr4Var.d = sr4Var.d;
                    rr4Var.S = sr4Var.T;
                    rr4Var.v = sr4Var.w;
                    gwb.v(rr4Var, o0);
                    dacVarArr[i] = o0;
                }
                return;
            default:
                for (int i2 = 0; i2 < dacVarArr.length; i2++) {
                    tecVar.a();
                    tecVar.b();
                    dac o02 = na4Var.o0(tecVar.d, 3);
                    sr4 sr4Var2 = (sr4) list.get(i2);
                    String str3 = sr4Var2.t;
                    if (!"application/cea-608".equals(str3) && !"application/cea-708".equals(str3)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    g5f.h(z2, "Invalid closed caption MIME type provided: %s", str3);
                    rr4 rr4Var2 = new rr4();
                    tecVar.b();
                    rr4Var2.a = tecVar.e;
                    rr4Var2.r = tl7.n("video/mp2t");
                    rr4Var2.s = tl7.n(str3);
                    rr4Var2.e = sr4Var2.e;
                    rr4Var2.d = sr4Var2.d;
                    rr4Var2.S = sr4Var2.T;
                    rr4Var2.v = sr4Var2.w;
                    gwb.v(rr4Var2, o02);
                    dacVarArr[i2] = o02;
                }
                return;
        }
    }
}
