package defpackage;

import java.util.Collections;
import java.util.List;
public final class lv3 implements zx3 {
    public final byte a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public final Object f;
    public Object g;

    public lv3(List list) {
        this.a = (byte) 0;
        this.f = list;
        this.g = new wbc[list.size()];
        this.c = -9223372036854775807L;
    }

    @Override
    public final void b(p68 p68Var) {
        wbc[] wbcVarArr;
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (p68Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (p68Var.A() != 32) {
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
                        if (p68Var.a() == 0) {
                            z = false;
                        } else {
                            if (p68Var.A() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                            return;
                        }
                    }
                    int i = p68Var.b;
                    int a = p68Var.a();
                    for (wbc wbcVar : (wbc[]) this.g) {
                        p68Var.N(i);
                        wbcVar.e(a, p68Var);
                    }
                    this.e += a;
                    return;
                }
                return;
            default:
                p68 p68Var2 = (p68) this.f;
                ((wbc) this.g).getClass();
                if (this.b) {
                    int a2 = p68Var.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int min = Math.min(a2, 10 - i2);
                        System.arraycopy(p68Var.a, p68Var.b, p68Var2.a, this.e, min);
                        if (this.e + min == 10) {
                            p68Var2.N(0);
                            if (73 == p68Var2.A() && 68 == p68Var2.A() && 51 == p68Var2.A()) {
                                p68Var2.O(3);
                                this.d = p68Var2.z() + 10;
                            } else {
                                zpd.f("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                                return;
                            }
                        }
                    }
                    int min2 = Math.min(a2, this.d - this.e);
                    ((wbc) this.g).e(min2, p68Var);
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
                    a7f.p(z);
                    for (wbc wbcVar : (wbc[]) this.g) {
                        wbcVar.a(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                    return;
                }
                return;
            default:
                ((wbc) this.g).getClass();
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    if (this.c == -9223372036854775807L) {
                        z = false;
                    }
                    a7f.p(z);
                    ((wbc) this.g).a(this.c, 1, this.d, 0, null);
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
    public final void h(bb4 bb4Var, mgc mgcVar) {
        switch (this.a) {
            case 0:
                wbc[] wbcVarArr = (wbc[]) this.g;
                for (int i = 0; i < wbcVarArr.length; i++) {
                    lgc lgcVar = (lgc) ((List) this.f).get(i);
                    mgcVar.a();
                    mgcVar.b();
                    wbc m0 = bb4Var.m0(mgcVar.d, 3);
                    es4 es4Var = new es4();
                    mgcVar.b();
                    es4Var.a = mgcVar.e;
                    es4Var.r = qm7.n("video/mp2t");
                    es4Var.s = qm7.n("application/dvbsubs");
                    es4Var.v = Collections.singletonList(lgcVar.b);
                    es4Var.d = lgcVar.a;
                    c4c.v(es4Var, m0);
                    wbcVarArr[i] = m0;
                }
                return;
            default:
                mgcVar.a();
                mgcVar.b();
                wbc m02 = bb4Var.m0(mgcVar.d, 5);
                this.g = m02;
                es4 es4Var2 = new es4();
                mgcVar.b();
                es4Var2.a = mgcVar.e;
                es4Var2.r = qm7.n("video/mp2t");
                es4Var2.s = qm7.n("application/id3");
                c4c.v(es4Var2, m02);
                return;
        }
    }

    private final void a() {
    }

    private final void c() {
    }

    public lv3() {
        this.a = (byte) 1;
        this.f = new p68(10);
        this.c = -9223372036854775807L;
    }
}
