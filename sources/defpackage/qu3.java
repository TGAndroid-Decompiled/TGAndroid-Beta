package defpackage;

import java.util.Collections;
import java.util.List;
public final class qu3 implements ex3 {
    public final byte a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public final Object f;
    public Object g;

    public qu3(List list) {
        this.a = (byte) 0;
        this.f = list;
        this.g = new v7c[list.size()];
        this.c = -9223372036854775807L;
    }

    @Override
    public final void b(d38 d38Var) {
        v7c[] v7cVarArr;
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (d38Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (d38Var.A() != 32) {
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
                        if (d38Var.a() == 0) {
                            z = false;
                        } else {
                            if (d38Var.A() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                            return;
                        }
                    }
                    int i = d38Var.b;
                    int a = d38Var.a();
                    for (v7c v7cVar : (v7c[]) this.g) {
                        d38Var.N(i);
                        v7cVar.e(a, d38Var);
                    }
                    this.e += a;
                    return;
                }
                return;
            default:
                d38 d38Var2 = (d38) this.f;
                ((v7c) this.g).getClass();
                if (this.b) {
                    int a2 = d38Var.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int min = Math.min(a2, 10 - i2);
                        System.arraycopy(d38Var.a, d38Var.b, d38Var2.a, this.e, min);
                        if (this.e + min == 10) {
                            d38Var2.N(0);
                            if (73 == d38Var2.A() && 68 == d38Var2.A() && 51 == d38Var2.A()) {
                                d38Var2.O(3);
                                this.d = d38Var2.z() + 10;
                            } else {
                                amd.f("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                                return;
                            }
                        }
                    }
                    int min2 = Math.min(a2, this.d - this.e);
                    ((v7c) this.g).e(min2, d38Var);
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
                    v2f.p(z);
                    for (v7c v7cVar : (v7c[]) this.g) {
                        v7cVar.a(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                    return;
                }
                return;
            default:
                ((v7c) this.g).getClass();
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    if (this.c == -9223372036854775807L) {
                        z = false;
                    }
                    v2f.p(z);
                    ((v7c) this.g).a(this.c, 1, this.d, 0, null);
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
    public final void h(ha4 ha4Var, jcc jccVar) {
        switch (this.a) {
            case 0:
                v7c[] v7cVarArr = (v7c[]) this.g;
                for (int i = 0; i < v7cVarArr.length; i++) {
                    icc iccVar = (icc) ((List) this.f).get(i);
                    jccVar.a();
                    jccVar.b();
                    v7c e0 = ha4Var.e0(jccVar.d, 3);
                    dr4 dr4Var = new dr4();
                    jccVar.b();
                    dr4Var.a = jccVar.e;
                    dr4Var.r = jk7.n("video/mp2t");
                    dr4Var.s = jk7.n("application/dvbsubs");
                    dr4Var.v = Collections.singletonList(iccVar.b);
                    dr4Var.d = iccVar.a;
                    zzb.v(dr4Var, e0);
                    v7cVarArr[i] = e0;
                }
                return;
            default:
                jccVar.a();
                jccVar.b();
                v7c e02 = ha4Var.e0(jccVar.d, 5);
                this.g = e02;
                dr4 dr4Var2 = new dr4();
                jccVar.b();
                dr4Var2.a = jccVar.e;
                dr4Var2.r = jk7.n("video/mp2t");
                dr4Var2.s = jk7.n("application/id3");
                zzb.v(dr4Var2, e02);
                return;
        }
    }

    private final void a() {
    }

    private final void c() {
    }

    public qu3() {
        this.a = (byte) 1;
        this.f = new d38(10);
        this.c = -9223372036854775807L;
    }
}
