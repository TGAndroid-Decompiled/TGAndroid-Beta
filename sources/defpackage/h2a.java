package defpackage;

import java.util.List;
public final class h2a {
    public final byte a;
    public final List b;
    public final y4c[] c;
    public final sv4 d;

    public h2a(List list, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = list;
                this.c = new y4c[list.size()];
                sv4 sv4Var = new sv4(new lrb(this, (byte) 9));
                this.d = sv4Var;
                sv4Var.o(3);
                return;
            default:
                this.b = list;
                this.c = new y4c[list.size()];
                this.d = new sv4(new y89(this, (byte) 26));
                return;
        }
    }

    public final void a(long j, n08 n08Var) {
        if (n08Var.a() >= 9) {
            int m = n08Var.m();
            int m2 = n08Var.m();
            int A = n08Var.A();
            if (m == 434 && m2 == 1195456820 && A == 3) {
                this.d.a(j, n08Var);
            }
        }
    }

    public final void b(j94 j94Var, m9c m9cVar) {
        boolean z;
        boolean z2;
        byte b = this.a;
        List list = this.b;
        y4c[] y4cVarArr = this.c;
        switch (b) {
            case 0:
                for (int i = 0; i < y4cVarArr.length; i++) {
                    m9cVar.a();
                    m9cVar.b();
                    y4c e0 = j94Var.e0(m9cVar.d, 3);
                    np4 np4Var = (np4) list.get(i);
                    String str = np4Var.t;
                    if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    kze.h(z, "Invalid closed caption MIME type provided: %s", str);
                    String str2 = np4Var.a;
                    if (str2 == null) {
                        m9cVar.b();
                        str2 = m9cVar.e;
                    }
                    mp4 mp4Var = new mp4();
                    mp4Var.a = str2;
                    mp4Var.r = hi7.n("video/mp2t");
                    mp4Var.s = hi7.n(str);
                    mp4Var.e = np4Var.e;
                    mp4Var.d = np4Var.d;
                    mp4Var.S = np4Var.T;
                    mp4Var.v = np4Var.w;
                    yqb.v(mp4Var, e0);
                    y4cVarArr[i] = e0;
                }
                return;
            default:
                for (int i2 = 0; i2 < y4cVarArr.length; i2++) {
                    m9cVar.a();
                    m9cVar.b();
                    y4c e02 = j94Var.e0(m9cVar.d, 3);
                    np4 np4Var2 = (np4) list.get(i2);
                    String str3 = np4Var2.t;
                    if (!"application/cea-608".equals(str3) && !"application/cea-708".equals(str3)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    kze.h(z2, "Invalid closed caption MIME type provided: %s", str3);
                    mp4 mp4Var2 = new mp4();
                    m9cVar.b();
                    mp4Var2.a = m9cVar.e;
                    mp4Var2.r = hi7.n("video/mp2t");
                    mp4Var2.s = hi7.n(str3);
                    mp4Var2.e = np4Var2.e;
                    mp4Var2.d = np4Var2.d;
                    mp4Var2.S = np4Var2.T;
                    mp4Var2.v = np4Var2.w;
                    yqb.v(mp4Var2, e02);
                    y4cVarArr[i2] = e02;
                }
                return;
        }
    }
}
