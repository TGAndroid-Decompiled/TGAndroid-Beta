package defpackage;

import java.util.Collections;
import java.util.List;
public final class nu3 implements hx3 {
    public final byte a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public final Object f;
    public Object g;

    public nu3(List list) {
        this.a = (byte) 0;
        this.f = list;
        this.g = new m8f[list.size()];
        this.c = -9223372036854775807L;
    }

    @Override
    public final void c(h48 h48Var) {
        m8f[] m8fVarArr;
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (h48Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (h48Var.A() != 32) {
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
                        if (h48Var.a() == 0) {
                            z = false;
                        } else {
                            if (h48Var.A() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                            return;
                        }
                    }
                    int i = h48Var.b;
                    int a = h48Var.a();
                    for (m8f m8fVar : (m8f[]) this.g) {
                        h48Var.N(i);
                        m8fVar.e(a, h48Var);
                    }
                    this.e += a;
                    return;
                }
                return;
            default:
                h48 h48Var2 = (h48) this.f;
                ((m8f) this.g).getClass();
                if (this.b) {
                    int a2 = h48Var.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int min = Math.min(a2, 10 - i2);
                        System.arraycopy(h48Var.a, h48Var.b, h48Var2.a, this.e, min);
                        if (this.e + min == 10) {
                            h48Var2.N(0);
                            if (73 == h48Var2.A() && 68 == h48Var2.A() && 51 == h48Var2.A()) {
                                h48Var2.O(3);
                                this.d = h48Var2.z() + 10;
                            } else {
                                log.g("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                                return;
                            }
                        }
                    }
                    int min2 = Math.min(a2, this.d - this.e);
                    ((m8f) this.g).e(min2, h48Var);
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
                    a7i.q(z);
                    for (m8f m8fVar : (m8f[]) this.g) {
                        m8fVar.a(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                    return;
                }
                return;
            default:
                ((m8f) this.g).getClass();
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    if (this.c == -9223372036854775807L) {
                        z = false;
                    }
                    a7i.q(z);
                    ((m8f) this.g).a(this.c, 1, this.d, 0, null);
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
    public final void h(y94 y94Var, mdf mdfVar) {
        switch (this.a) {
            case 0:
                m8f[] m8fVarArr = (m8f[]) this.g;
                for (int i = 0; i < m8fVarArr.length; i++) {
                    ldf ldfVar = (ldf) ((List) this.f).get(i);
                    mdfVar.a();
                    mdfVar.b();
                    m8f D1 = y94Var.D1(mdfVar.d, 3);
                    pq4 pq4Var = new pq4();
                    mdfVar.b();
                    pq4Var.a = mdfVar.e;
                    pq4Var.r = rj7.n("video/mp2t");
                    pq4Var.s = rj7.n("application/dvbsubs");
                    pq4Var.v = Collections.singletonList(ldfVar.b);
                    pq4Var.d = ldfVar.a;
                    loa.t(pq4Var, D1);
                    m8fVarArr[i] = D1;
                }
                return;
            default:
                mdfVar.a();
                mdfVar.b();
                m8f D12 = y94Var.D1(mdfVar.d, 5);
                this.g = D12;
                pq4 pq4Var2 = new pq4();
                mdfVar.b();
                pq4Var2.a = mdfVar.e;
                pq4Var2.r = rj7.n("video/mp2t");
                pq4Var2.s = rj7.n("application/id3");
                loa.t(pq4Var2, D12);
                return;
        }
    }

    private final void a() {
    }

    private final void b() {
    }

    public nu3() {
        this.a = (byte) 1;
        this.f = new h48(10);
        this.c = -9223372036854775807L;
    }
}
