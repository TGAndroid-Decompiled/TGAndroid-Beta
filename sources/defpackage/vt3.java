package defpackage;

import java.util.Collections;
import java.util.List;
public final class vt3 implements jw3 {
    public final byte a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public final Object f;
    public Object g;

    public vt3(List list) {
        this.a = (byte) 0;
        this.f = list;
        this.g = new c7c[list.size()];
        this.c = -9223372036854775807L;
    }

    @Override
    public final void b(n28 n28Var) {
        c7c[] c7cVarArr;
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (n28Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (n28Var.A() != 32) {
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
                        if (n28Var.a() == 0) {
                            z = false;
                        } else {
                            if (n28Var.A() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                            return;
                        }
                    }
                    int i = n28Var.b;
                    int a = n28Var.a();
                    for (c7c c7cVar : (c7c[]) this.g) {
                        n28Var.N(i);
                        c7cVar.e(a, n28Var);
                    }
                    this.e += a;
                    return;
                }
                return;
            default:
                n28 n28Var2 = (n28) this.f;
                ((c7c) this.g).getClass();
                if (this.b) {
                    int a2 = n28Var.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int min = Math.min(a2, 10 - i2);
                        System.arraycopy(n28Var.a, n28Var.b, n28Var2.a, this.e, min);
                        if (this.e + min == 10) {
                            n28Var2.N(0);
                            if (73 == n28Var2.A() && 68 == n28Var2.A() && 51 == n28Var2.A()) {
                                n28Var2.O(3);
                                this.d = n28Var2.z() + 10;
                            } else {
                                bld.f("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                                return;
                            }
                        }
                    }
                    int min2 = Math.min(a2, this.d - this.e);
                    ((c7c) this.g).e(min2, n28Var);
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
                    y1f.p(z);
                    for (c7c c7cVar : (c7c[]) this.g) {
                        c7cVar.a(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                    return;
                }
                return;
            default:
                ((c7c) this.g).getClass();
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    if (this.c == -9223372036854775807L) {
                        z = false;
                    }
                    y1f.p(z);
                    ((c7c) this.g).a(this.c, 1, this.d, 0, null);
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
    public final void h(m94 m94Var, qbc qbcVar) {
        switch (this.a) {
            case 0:
                c7c[] c7cVarArr = (c7c[]) this.g;
                for (int i = 0; i < c7cVarArr.length; i++) {
                    pbc pbcVar = (pbc) ((List) this.f).get(i);
                    qbcVar.a();
                    qbcVar.b();
                    c7c c0 = m94Var.c0(qbcVar.d, 3);
                    iq4 iq4Var = new iq4();
                    qbcVar.b();
                    iq4Var.a = qbcVar.e;
                    iq4Var.r = pj7.n("video/mp2t");
                    iq4Var.s = pj7.n("application/dvbsubs");
                    iq4Var.v = Collections.singletonList(pbcVar.b);
                    iq4Var.d = pbcVar.a;
                    psb.w(iq4Var, c0);
                    c7cVarArr[i] = c0;
                }
                return;
            default:
                qbcVar.a();
                qbcVar.b();
                c7c c02 = m94Var.c0(qbcVar.d, 5);
                this.g = c02;
                iq4 iq4Var2 = new iq4();
                qbcVar.b();
                iq4Var2.a = qbcVar.e;
                iq4Var2.r = pj7.n("video/mp2t");
                iq4Var2.s = pj7.n("application/id3");
                psb.w(iq4Var2, c02);
                return;
        }
    }

    private final void a() {
    }

    private final void c() {
    }

    public vt3() {
        this.a = (byte) 1;
        this.f = new n28(10);
        this.c = -9223372036854775807L;
    }
}
