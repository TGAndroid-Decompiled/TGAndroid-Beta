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
        this.g = new x6c[list.size()];
        this.c = -9223372036854775807L;
    }

    @Override
    public final void b(j28 j28Var) {
        x6c[] x6cVarArr;
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (j28Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (j28Var.A() != 32) {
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
                        if (j28Var.a() == 0) {
                            z = false;
                        } else {
                            if (j28Var.A() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                            return;
                        }
                    }
                    int i = j28Var.b;
                    int a = j28Var.a();
                    for (x6c x6cVar : (x6c[]) this.g) {
                        j28Var.N(i);
                        x6cVar.e(a, j28Var);
                    }
                    this.e += a;
                    return;
                }
                return;
            default:
                j28 j28Var2 = (j28) this.f;
                ((x6c) this.g).getClass();
                if (this.b) {
                    int a2 = j28Var.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int min = Math.min(a2, 10 - i2);
                        System.arraycopy(j28Var.a, j28Var.b, j28Var2.a, this.e, min);
                        if (this.e + min == 10) {
                            j28Var2.N(0);
                            if (73 == j28Var2.A() && 68 == j28Var2.A() && 51 == j28Var2.A()) {
                                j28Var2.O(3);
                                this.d = j28Var2.z() + 10;
                            } else {
                                xkd.f("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                                return;
                            }
                        }
                    }
                    int min2 = Math.min(a2, this.d - this.e);
                    ((x6c) this.g).e(min2, j28Var);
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
                    u1f.p(z);
                    for (x6c x6cVar : (x6c[]) this.g) {
                        x6cVar.a(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                    return;
                }
                return;
            default:
                ((x6c) this.g).getClass();
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    if (this.c == -9223372036854775807L) {
                        z = false;
                    }
                    u1f.p(z);
                    ((x6c) this.g).a(this.c, 1, this.d, 0, null);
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
    public final void h(m94 m94Var, kbc kbcVar) {
        switch (this.a) {
            case 0:
                x6c[] x6cVarArr = (x6c[]) this.g;
                for (int i = 0; i < x6cVarArr.length; i++) {
                    jbc jbcVar = (jbc) ((List) this.f).get(i);
                    kbcVar.a();
                    kbcVar.b();
                    x6c c0 = m94Var.c0(kbcVar.d, 3);
                    iq4 iq4Var = new iq4();
                    kbcVar.b();
                    iq4Var.a = kbcVar.e;
                    iq4Var.r = oj7.n("video/mp2t");
                    iq4Var.s = oj7.n("application/dvbsubs");
                    iq4Var.v = Collections.singletonList(jbcVar.b);
                    iq4Var.d = jbcVar.a;
                    ksb.w(iq4Var, c0);
                    x6cVarArr[i] = c0;
                }
                return;
            default:
                kbcVar.a();
                kbcVar.b();
                x6c c02 = m94Var.c0(kbcVar.d, 5);
                this.g = c02;
                iq4 iq4Var2 = new iq4();
                kbcVar.b();
                iq4Var2.a = kbcVar.e;
                iq4Var2.r = oj7.n("video/mp2t");
                iq4Var2.s = oj7.n("application/id3");
                ksb.w(iq4Var2, c02);
                return;
        }
    }

    private final void a() {
    }

    private final void c() {
    }

    public vt3() {
        this.a = (byte) 1;
        this.f = new j28(10);
        this.c = -9223372036854775807L;
    }
}
