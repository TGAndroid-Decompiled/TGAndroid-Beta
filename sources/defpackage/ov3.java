package defpackage;

import java.util.Collections;
import java.util.List;
public final class ov3 implements cy3 {
    public final byte a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public final Object f;
    public Object g;

    public ov3(List list) {
        this.a = (byte) 0;
        this.f = list;
        this.g = new fcc[list.size()];
        this.c = -9223372036854775807L;
    }

    @Override
    public final void b(t68 t68Var) {
        fcc[] fccVarArr;
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (t68Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (t68Var.A() != 32) {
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
                        if (t68Var.a() == 0) {
                            z = false;
                        } else {
                            if (t68Var.A() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                            return;
                        }
                    }
                    int i = t68Var.b;
                    int a = t68Var.a();
                    for (fcc fccVar : (fcc[]) this.g) {
                        t68Var.N(i);
                        fccVar.e(a, t68Var);
                    }
                    this.e += a;
                    return;
                }
                return;
            default:
                t68 t68Var2 = (t68) this.f;
                ((fcc) this.g).getClass();
                if (this.b) {
                    int a2 = t68Var.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int min = Math.min(a2, 10 - i2);
                        System.arraycopy(t68Var.a, t68Var.b, t68Var2.a, this.e, min);
                        if (this.e + min == 10) {
                            t68Var2.N(0);
                            if (73 == t68Var2.A() && 68 == t68Var2.A() && 51 == t68Var2.A()) {
                                t68Var2.O(3);
                                this.d = t68Var2.z() + 10;
                            } else {
                                lqd.f("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                                return;
                            }
                        }
                    }
                    int min2 = Math.min(a2, this.d - this.e);
                    ((fcc) this.g).e(min2, t68Var);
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
                    m7f.p(z);
                    for (fcc fccVar : (fcc[]) this.g) {
                        fccVar.a(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                    return;
                }
                return;
            default:
                ((fcc) this.g).getClass();
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    if (this.c == -9223372036854775807L) {
                        z = false;
                    }
                    m7f.p(z);
                    ((fcc) this.g).a(this.c, 1, this.d, 0, null);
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
    public final void h(eb4 eb4Var, vgc vgcVar) {
        switch (this.a) {
            case 0:
                fcc[] fccVarArr = (fcc[]) this.g;
                for (int i = 0; i < fccVarArr.length; i++) {
                    ugc ugcVar = (ugc) ((List) this.f).get(i);
                    vgcVar.a();
                    vgcVar.b();
                    fcc m0 = eb4Var.m0(vgcVar.d, 3);
                    hs4 hs4Var = new hs4();
                    vgcVar.b();
                    hs4Var.a = vgcVar.e;
                    hs4Var.r = um7.n("video/mp2t");
                    hs4Var.s = um7.n("application/dvbsubs");
                    hs4Var.v = Collections.singletonList(ugcVar.b);
                    hs4Var.d = ugcVar.a;
                    l4c.v(hs4Var, m0);
                    fccVarArr[i] = m0;
                }
                return;
            default:
                vgcVar.a();
                vgcVar.b();
                fcc m02 = eb4Var.m0(vgcVar.d, 5);
                this.g = m02;
                hs4 hs4Var2 = new hs4();
                vgcVar.b();
                hs4Var2.a = vgcVar.e;
                hs4Var2.r = um7.n("video/mp2t");
                hs4Var2.s = um7.n("application/id3");
                l4c.v(hs4Var2, m02);
                return;
        }
    }

    private final void a() {
    }

    private final void c() {
    }

    public ov3() {
        this.a = (byte) 1;
        this.f = new t68(10);
        this.c = -9223372036854775807L;
    }
}
