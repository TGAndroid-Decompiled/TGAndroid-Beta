package defpackage;

import java.util.List;
public final class g3a {
    public final byte a;
    public final List b;
    public final v5c[] c;
    public final sv4 d;

    public g3a(List list, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = list;
                this.c = new v5c[list.size()];
                sv4 sv4Var = new sv4(new dxb(this, (byte) 6));
                this.d = sv4Var;
                sv4Var.o(3);
                return;
            default:
                this.b = list;
                this.c = new v5c[list.size()];
                this.d = new sv4(new pi9(this, (byte) 23));
                return;
        }
    }

    public final void a(long j, i18 i18Var) {
        if (i18Var.a() >= 9) {
            int m = i18Var.m();
            int m2 = i18Var.m();
            int A = i18Var.A();
            if (m == 434 && m2 == 1195456820 && A == 3) {
                this.d.a(j, i18Var);
            }
        }
    }

    public final void b(r84 r84Var, iac iacVar) {
        boolean z;
        boolean z2;
        byte b = this.a;
        List list = this.b;
        v5c[] v5cVarArr = this.c;
        switch (b) {
            case 0:
                for (int i = 0; i < v5cVarArr.length; i++) {
                    iacVar.a();
                    iacVar.b();
                    v5c e0 = r84Var.e0(iacVar.d, 3);
                    np4 np4Var = (np4) list.get(i);
                    String str = np4Var.t;
                    if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    u0f.h(z, "Invalid closed caption MIME type provided: %s", str);
                    String str2 = np4Var.a;
                    if (str2 == null) {
                        iacVar.b();
                        str2 = iacVar.e;
                    }
                    mp4 mp4Var = new mp4();
                    mp4Var.a = str2;
                    mp4Var.r = oi7.n("video/mp2t");
                    mp4Var.s = oi7.n(str);
                    mp4Var.e = np4Var.e;
                    mp4Var.d = np4Var.d;
                    mp4Var.S = np4Var.T;
                    mp4Var.v = np4Var.w;
                    irb.w(mp4Var, e0);
                    v5cVarArr[i] = e0;
                }
                return;
            default:
                for (int i2 = 0; i2 < v5cVarArr.length; i2++) {
                    iacVar.a();
                    iacVar.b();
                    v5c e02 = r84Var.e0(iacVar.d, 3);
                    np4 np4Var2 = (np4) list.get(i2);
                    String str3 = np4Var2.t;
                    if (!"application/cea-608".equals(str3) && !"application/cea-708".equals(str3)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    u0f.h(z2, "Invalid closed caption MIME type provided: %s", str3);
                    mp4 mp4Var2 = new mp4();
                    iacVar.b();
                    mp4Var2.a = iacVar.e;
                    mp4Var2.r = oi7.n("video/mp2t");
                    mp4Var2.s = oi7.n(str3);
                    mp4Var2.e = np4Var2.e;
                    mp4Var2.d = np4Var2.d;
                    mp4Var2.S = np4Var2.T;
                    mp4Var2.v = np4Var2.w;
                    irb.w(mp4Var2, e02);
                    v5cVarArr[i2] = e02;
                }
                return;
        }
    }
}
