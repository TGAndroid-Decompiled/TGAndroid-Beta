package defpackage;

import java.util.List;
public final class q3a {
    public final byte a;
    public final List b;
    public final m8f[] c;
    public final dx4 d;

    public q3a(List list, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = list;
                this.c = new m8f[list.size()];
                dx4 dx4Var = new dx4(new i9b(this, (byte) 23));
                this.d = dx4Var;
                dx4Var.o(3);
                return;
            default:
                this.b = list;
                this.c = new m8f[list.size()];
                this.d = new dx4(new uv9(this, (byte) 4));
                return;
        }
    }

    public final void a(long j, h48 h48Var) {
        if (h48Var.a() >= 9) {
            int m = h48Var.m();
            int m2 = h48Var.m();
            int A = h48Var.A();
            if (m == 434 && m2 == 1195456820 && A == 3) {
                this.d.a(j, h48Var);
            }
        }
    }

    public final void b(y94 y94Var, mdf mdfVar) {
        boolean z;
        boolean z2;
        byte b = this.a;
        List list = this.b;
        m8f[] m8fVarArr = this.c;
        switch (b) {
            case 0:
                for (int i = 0; i < m8fVarArr.length; i++) {
                    mdfVar.a();
                    mdfVar.b();
                    m8f D1 = y94Var.D1(mdfVar.d, 3);
                    qq4 qq4Var = (qq4) list.get(i);
                    String str = qq4Var.t;
                    if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    a7i.h(z, "Invalid closed caption MIME type provided: %s", str);
                    String str2 = qq4Var.a;
                    if (str2 == null) {
                        mdfVar.b();
                        str2 = mdfVar.e;
                    }
                    pq4 pq4Var = new pq4();
                    pq4Var.a = str2;
                    pq4Var.r = rj7.n("video/mp2t");
                    pq4Var.s = rj7.n(str);
                    pq4Var.e = qq4Var.e;
                    pq4Var.d = qq4Var.d;
                    pq4Var.S = qq4Var.T;
                    pq4Var.v = qq4Var.w;
                    loa.t(pq4Var, D1);
                    m8fVarArr[i] = D1;
                }
                return;
            default:
                for (int i2 = 0; i2 < m8fVarArr.length; i2++) {
                    mdfVar.a();
                    mdfVar.b();
                    m8f D12 = y94Var.D1(mdfVar.d, 3);
                    qq4 qq4Var2 = (qq4) list.get(i2);
                    String str3 = qq4Var2.t;
                    if (!"application/cea-608".equals(str3) && !"application/cea-708".equals(str3)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    a7i.h(z2, "Invalid closed caption MIME type provided: %s", str3);
                    pq4 pq4Var2 = new pq4();
                    mdfVar.b();
                    pq4Var2.a = mdfVar.e;
                    pq4Var2.r = rj7.n("video/mp2t");
                    pq4Var2.s = rj7.n(str3);
                    pq4Var2.e = qq4Var2.e;
                    pq4Var2.d = qq4Var2.d;
                    pq4Var2.S = qq4Var2.T;
                    pq4Var2.v = qq4Var2.w;
                    loa.t(pq4Var2, D12);
                    m8fVarArr[i2] = D12;
                }
                return;
        }
    }
}
