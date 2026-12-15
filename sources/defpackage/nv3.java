package defpackage;

import java.util.Collections;
import java.util.List;
public final class nv3 implements by3 {
    public final byte a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public final Object f;
    public Object g;

    public nv3(List list) {
        this.a = (byte) 0;
        this.f = list;
        this.g = new dcc[list.size()];
        this.c = -9223372036854775807L;
    }

    @Override
    public final void b(s68 s68Var) {
        dcc[] dccVarArr;
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (s68Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (s68Var.A() != 32) {
                                this.b = false;
                            }
                            this.d--;
                            z2 = this.b;
                        }
                        if (!z2) {
                            return;
                        }
                    }
                    if (this.d == 1) {
                        if (s68Var.a() == 0) {
                            z = false;
                        } else {
                            if (s68Var.A() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                            return;
                        }
                    }
                    int i = s68Var.b;
                    int a = s68Var.a();
                    for (dcc dccVar : (dcc[]) this.g) {
                        s68Var.N(i);
                        dccVar.e(a, s68Var);
                    }
                    this.e += a;
                    return;
                }
                return;
            default:
                s68 s68Var2 = (s68) this.f;
                ((dcc) this.g).getClass();
                if (this.b) {
                    int a2 = s68Var.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int min = Math.min(a2, 10 - i2);
                        System.arraycopy(s68Var.a, s68Var.b, s68Var2.a, this.e, min);
                        if (this.e + min == 10) {
                            s68Var2.N(0);
                            if (73 == s68Var2.A() && 68 == s68Var2.A() && 51 == s68Var2.A()) {
                                s68Var2.O(3);
                                this.d = s68Var2.z() + 10;
                            } else {
                                jqd.f("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                                return;
                            }
                        }
                    }
                    int min2 = Math.min(a2, this.d - this.e);
                    ((dcc) this.g).e(min2, s68Var);
                    this.e += min2;
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
        switch (this.a) {
            case 0:
                this.b = false;
                this.c = -9223372036854775807L;
                return;
            default:
                this.b = false;
                this.c = -9223372036854775807L;
                return;
        }
    }

    @Override
    public final void e() {
        int i;
        boolean z = true;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.c == -9223372036854775807L) {
                        z = false;
                    }
                    k7f.p(z);
                    for (dcc dccVar : (dcc[]) this.g) {
                        dccVar.a(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                    return;
                }
                return;
            default:
                ((dcc) this.g).getClass();
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    if (this.c == -9223372036854775807L) {
                        z = false;
                    }
                    k7f.p(z);
                    ((dcc) this.g).a(this.c, 1, this.d, 0, null);
                    this.b = false;
                    return;
                }
                return;
        }
    }

    @Override
    public final void f() {
        byte b = this.a;
    }

    @Override
    public final void g(int i, long j) {
        int i2 = i & 4;
        switch (this.a) {
            case 0:
                if (i2 != 0) {
                    this.b = true;
                    this.c = j;
                    this.e = 0;
                    this.d = 2;
                    return;
                }
                return;
            default:
                if (i2 != 0) {
                    this.b = true;
                    this.c = j;
                    this.d = 0;
                    this.e = 0;
                    return;
                }
                return;
        }
    }

    @Override
    public final void h(db4 db4Var, tgc tgcVar) {
        switch (this.a) {
            case 0:
                dcc[] dccVarArr = (dcc[]) this.g;
                for (int i = 0; i < dccVarArr.length; i++) {
                    sgc sgcVar = (sgc) ((List) this.f).get(i);
                    tgcVar.a();
                    tgcVar.b();
                    dcc m0 = db4Var.m0(tgcVar.d, 3);
                    gs4 gs4Var = new gs4();
                    tgcVar.b();
                    gs4Var.a = tgcVar.e;
                    gs4Var.r = tm7.n("video/mp2t");
                    gs4Var.s = tm7.n("application/dvbsubs");
                    gs4Var.v = Collections.singletonList(sgcVar.b);
                    gs4Var.d = sgcVar.a;
                    j4c.v(gs4Var, m0);
                    dccVarArr[i] = m0;
                }
                return;
            default:
                tgcVar.a();
                tgcVar.b();
                dcc m02 = db4Var.m0(tgcVar.d, 5);
                this.g = m02;
                gs4 gs4Var2 = new gs4();
                tgcVar.b();
                gs4Var2.a = tgcVar.e;
                gs4Var2.r = tm7.n("video/mp2t");
                gs4Var2.s = tm7.n("application/id3");
                j4c.v(gs4Var2, m02);
                return;
        }
    }

    private final void a() {
    }

    private final void c() {
    }

    public nv3() {
        this.a = (byte) 1;
        this.f = new s68(10);
        this.c = -9223372036854775807L;
    }
}
