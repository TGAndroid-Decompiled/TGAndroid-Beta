package defpackage;

import java.util.Collections;
import java.util.List;
public final class pu3 implements dx3 {
    public final byte a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public final Object f;
    public Object g;

    public pu3(List list) {
        this.a = (byte) 0;
        this.f = list;
        this.g = new u7c[list.size()];
        this.c = -9223372036854775807L;
    }

    @Override
    public final void b(c38 c38Var) {
        u7c[] u7cVarArr;
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (c38Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (c38Var.A() != 32) {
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
                        if (c38Var.a() == 0) {
                            z = false;
                        } else {
                            if (c38Var.A() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                            return;
                        }
                    }
                    int i = c38Var.b;
                    int a = c38Var.a();
                    for (u7c u7cVar : (u7c[]) this.g) {
                        c38Var.N(i);
                        u7cVar.e(a, c38Var);
                    }
                    this.e += a;
                    return;
                }
                return;
            default:
                c38 c38Var2 = (c38) this.f;
                ((u7c) this.g).getClass();
                if (this.b) {
                    int a2 = c38Var.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int min = Math.min(a2, 10 - i2);
                        System.arraycopy(c38Var.a, c38Var.b, c38Var2.a, this.e, min);
                        if (this.e + min == 10) {
                            c38Var2.N(0);
                            if (73 == c38Var2.A() && 68 == c38Var2.A() && 51 == c38Var2.A()) {
                                c38Var2.O(3);
                                this.d = c38Var2.z() + 10;
                            } else {
                                amd.f("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                                return;
                            }
                        }
                    }
                    int min2 = Math.min(a2, this.d - this.e);
                    ((u7c) this.g).e(min2, c38Var);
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
                    for (u7c u7cVar : (u7c[]) this.g) {
                        u7cVar.a(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                    return;
                }
                return;
            default:
                ((u7c) this.g).getClass();
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    if (this.c == -9223372036854775807L) {
                        z = false;
                    }
                    v2f.p(z);
                    ((u7c) this.g).a(this.c, 1, this.d, 0, null);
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
    public final void h(ga4 ga4Var, icc iccVar) {
        switch (this.a) {
            case 0:
                u7c[] u7cVarArr = (u7c[]) this.g;
                for (int i = 0; i < u7cVarArr.length; i++) {
                    hcc hccVar = (hcc) ((List) this.f).get(i);
                    iccVar.a();
                    iccVar.b();
                    u7c e0 = ga4Var.e0(iccVar.d, 3);
                    br4 br4Var = new br4();
                    iccVar.b();
                    br4Var.a = iccVar.e;
                    br4Var.r = ik7.n("video/mp2t");
                    br4Var.s = ik7.n("application/dvbsubs");
                    br4Var.v = Collections.singletonList(hccVar.b);
                    br4Var.d = hccVar.a;
                    ttb.v(br4Var, e0);
                    u7cVarArr[i] = e0;
                }
                return;
            default:
                iccVar.a();
                iccVar.b();
                u7c e02 = ga4Var.e0(iccVar.d, 5);
                this.g = e02;
                br4 br4Var2 = new br4();
                iccVar.b();
                br4Var2.a = iccVar.e;
                br4Var2.r = ik7.n("video/mp2t");
                br4Var2.s = ik7.n("application/id3");
                ttb.v(br4Var2, e02);
                return;
        }
    }

    private final void a() {
    }

    private final void c() {
    }

    public pu3() {
        this.a = (byte) 1;
        this.f = new c38(10);
        this.c = -9223372036854775807L;
    }
}
