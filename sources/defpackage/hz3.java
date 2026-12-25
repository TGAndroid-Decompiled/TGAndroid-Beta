package defpackage;

import java.util.Collections;
import java.util.List;
public final class hz3 implements d24 {
    public final byte a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public final Object f;
    public Object g;

    public hz3(List list) {
        this.a = (byte) 0;
        this.f = list;
        this.g = new llc[list.size()];
        this.c = -9223372036854775807L;
    }

    @Override
    public final void a(yd8 yd8Var) {
        llc[] llcVarArr;
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (yd8Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (yd8Var.A() != 32) {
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
                        if (yd8Var.a() == 0) {
                            z = false;
                        } else {
                            if (yd8Var.A() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                            return;
                        }
                    }
                    int i = yd8Var.b;
                    int a = yd8Var.a();
                    for (llc llcVar : (llc[]) this.g) {
                        yd8Var.N(i);
                        llcVar.e(a, yd8Var);
                    }
                    this.e += a;
                    return;
                }
                return;
            default:
                yd8 yd8Var2 = (yd8) this.f;
                ((llc) this.g).getClass();
                if (this.b) {
                    int a2 = yd8Var.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int min = Math.min(a2, 10 - i2);
                        System.arraycopy(yd8Var.a, yd8Var.b, yd8Var2.a, this.e, min);
                        if (this.e + min == 10) {
                            yd8Var2.N(0);
                            if (73 == yd8Var2.A() && 68 == yd8Var2.A() && 51 == yd8Var2.A()) {
                                yd8Var2.O(3);
                                this.d = yd8Var2.z() + 10;
                            } else {
                                b2e.g("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                                return;
                            }
                        }
                    }
                    int min2 = Math.min(a2, this.d - this.e);
                    ((llc) this.g).e(min2, yd8Var);
                    this.e += min2;
                    return;
                }
                return;
        }
    }

    @Override
    public final void c() {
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
    public final void d() {
        int i;
        boolean z = true;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.c == -9223372036854775807L) {
                        z = false;
                    }
                    tjf.q(z);
                    for (llc llcVar : (llc[]) this.g) {
                        llcVar.a(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                    return;
                }
                return;
            default:
                ((llc) this.g).getClass();
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    if (this.c == -9223372036854775807L) {
                        z = false;
                    }
                    tjf.q(z);
                    ((llc) this.g).a(this.c, 1, this.d, 0, null);
                    this.b = false;
                    return;
                }
                return;
        }
    }

    @Override
    public final void e() {
        byte b = this.a;
    }

    @Override
    public final void f(int i, long j) {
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
    public final void g(tf4 tf4Var, iqc iqcVar) {
        switch (this.a) {
            case 0:
                llc[] llcVarArr = (llc[]) this.g;
                for (int i = 0; i < llcVarArr.length; i++) {
                    hqc hqcVar = (hqc) ((List) this.f).get(i);
                    iqcVar.a();
                    iqcVar.b();
                    llc m1 = tf4Var.m1(iqcVar.d, 3);
                    fx4 fx4Var = new fx4();
                    iqcVar.b();
                    fx4Var.a = iqcVar.e;
                    fx4Var.r = lt7.n("video/mp2t");
                    fx4Var.s = lt7.n("application/dvbsubs");
                    fx4Var.v = Collections.singletonList(hqcVar.b);
                    fx4Var.d = hqcVar.a;
                    bxb.t(fx4Var, m1);
                    llcVarArr[i] = m1;
                }
                return;
            default:
                iqcVar.a();
                iqcVar.b();
                llc m12 = tf4Var.m1(iqcVar.d, 5);
                this.g = m12;
                fx4 fx4Var2 = new fx4();
                iqcVar.b();
                fx4Var2.a = iqcVar.e;
                fx4Var2.r = lt7.n("video/mp2t");
                fx4Var2.s = lt7.n("application/id3");
                bxb.t(fx4Var2, m12);
                return;
        }
    }

    private final void b() {
    }

    private final void h() {
    }

    public hz3() {
        this.a = (byte) 1;
        this.f = new yd8(10);
        this.c = -9223372036854775807L;
    }
}
