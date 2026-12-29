package defpackage;

import java.util.Collections;
import java.util.List;
public final class dw3 implements zy3 {
    public final byte a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public final Object f;
    public Object g;

    public dw3(List list) {
        this.a = (byte) 0;
        this.f = list;
        this.g = new e0f[list.size()];
        this.c = -9223372036854775807L;
    }

    @Override
    public final void e(r88 r88Var) {
        e0f[] e0fVarArr;
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (r88Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (r88Var.A() != 32) {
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
                        if (r88Var.a() == 0) {
                            z = false;
                        } else {
                            if (r88Var.A() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                            return;
                        }
                    }
                    int i = r88Var.b;
                    int a = r88Var.a();
                    for (e0f e0fVar : (e0f[]) this.g) {
                        r88Var.N(i);
                        e0fVar.e(a, r88Var);
                    }
                    this.e += a;
                    return;
                }
                return;
            default:
                r88 r88Var2 = (r88) this.f;
                ((e0f) this.g).getClass();
                if (this.b) {
                    int a2 = r88Var.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int min = Math.min(a2, 10 - i2);
                        System.arraycopy(r88Var.a, r88Var.b, r88Var2.a, this.e, min);
                        if (this.e + min == 10) {
                            r88Var2.N(0);
                            if (73 == r88Var2.A() && 68 == r88Var2.A() && 51 == r88Var2.A()) {
                                r88Var2.O(3);
                                this.d = r88Var2.z() + 10;
                            } else {
                                tgg.g("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                                return;
                            }
                        }
                    }
                    int min2 = Math.min(a2, this.d - this.e);
                    ((e0f) this.g).e(min2, r88Var);
                    this.e += min2;
                    return;
                }
                return;
        }
    }

    @Override
    public final void g() {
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
    public final void h() {
        int i;
        boolean z = true;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.c == -9223372036854775807L) {
                        z = false;
                    }
                    wyh.q(z);
                    for (e0f e0fVar : (e0f[]) this.g) {
                        e0fVar.a(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                    return;
                }
                return;
            default:
                ((e0f) this.g).getClass();
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    if (this.c == -9223372036854775807L) {
                        z = false;
                    }
                    wyh.q(z);
                    ((e0f) this.g).a(this.c, 1, this.d, 0, null);
                    this.b = false;
                    return;
                }
                return;
        }
    }

    @Override
    public final void i() {
        byte b = this.a;
    }

    @Override
    public final void j(int i, long j) {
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
    public final void k(zb4 zb4Var, g5f g5fVar) {
        switch (this.a) {
            case 0:
                e0f[] e0fVarArr = (e0f[]) this.g;
                for (int i = 0; i < e0fVarArr.length; i++) {
                    f5f f5fVar = (f5f) ((List) this.f).get(i);
                    g5fVar.a();
                    g5fVar.b();
                    e0f Z0 = zb4Var.Z0(g5fVar.d, 3);
                    dt4 dt4Var = new dt4();
                    g5fVar.b();
                    dt4Var.a = g5fVar.e;
                    dt4Var.r = xn7.n("video/mp2t");
                    dt4Var.s = xn7.n("application/dvbsubs");
                    dt4Var.v = Collections.singletonList(f5fVar.b);
                    dt4Var.d = f5fVar.a;
                    mob.u(dt4Var, Z0);
                    e0fVarArr[i] = Z0;
                }
                return;
            default:
                g5fVar.a();
                g5fVar.b();
                e0f Z02 = zb4Var.Z0(g5fVar.d, 5);
                this.g = Z02;
                dt4 dt4Var2 = new dt4();
                g5fVar.b();
                dt4Var2.a = g5fVar.e;
                dt4Var2.r = xn7.n("video/mp2t");
                dt4Var2.s = xn7.n("application/id3");
                mob.u(dt4Var2, Z02);
                return;
        }
    }

    private final void a() {
    }

    private final void b() {
    }

    public dw3() {
        this.a = (byte) 1;
        this.f = new r88(10);
        this.c = -9223372036854775807L;
    }
}
