package defpackage;

import java.util.Collections;
import java.util.List;
public final class vu3 implements jx3 {
    public final byte a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public final Object f;
    public Object g;

    public vu3(List list) {
        this.a = (byte) 0;
        this.f = list;
        this.g = new p9c[list.size()];
        this.c = -9223372036854775807L;
    }

    @Override
    public final void b(r48 r48Var) {
        p9c[] p9cVarArr;
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (r48Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (r48Var.A() != 32) {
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
                        if (r48Var.a() == 0) {
                            z = false;
                        } else {
                            if (r48Var.A() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                            return;
                        }
                    }
                    int i = r48Var.b;
                    int a = r48Var.a();
                    for (p9c p9cVar : (p9c[]) this.g) {
                        r48Var.N(i);
                        p9cVar.e(a, r48Var);
                    }
                    this.e += a;
                    return;
                }
                return;
            default:
                r48 r48Var2 = (r48) this.f;
                ((p9c) this.g).getClass();
                if (this.b) {
                    int a2 = r48Var.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int min = Math.min(a2, 10 - i2);
                        System.arraycopy(r48Var.a, r48Var.b, r48Var2.a, this.e, min);
                        if (this.e + min == 10) {
                            r48Var2.N(0);
                            if (73 == r48Var2.A() && 68 == r48Var2.A() && 51 == r48Var2.A()) {
                                r48Var2.O(3);
                                this.d = r48Var2.z() + 10;
                            } else {
                                vnd.f("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                                return;
                            }
                        }
                    }
                    int min2 = Math.min(a2, this.d - this.e);
                    ((p9c) this.g).e(min2, r48Var);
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
                    u4f.p(z);
                    for (p9c p9cVar : (p9c[]) this.g) {
                        p9cVar.a(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                    return;
                }
                return;
            default:
                ((p9c) this.g).getClass();
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    if (this.c == -9223372036854775807L) {
                        z = false;
                    }
                    u4f.p(z);
                    ((p9c) this.g).a(this.c, 1, this.d, 0, null);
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
    public final void h(ka4 ka4Var, eec eecVar) {
        switch (this.a) {
            case 0:
                p9c[] p9cVarArr = (p9c[]) this.g;
                for (int i = 0; i < p9cVarArr.length; i++) {
                    dec decVar = (dec) ((List) this.f).get(i);
                    eecVar.a();
                    eecVar.b();
                    p9c a0 = ka4Var.a0(eecVar.d, 3);
                    nr4 nr4Var = new nr4();
                    eecVar.b();
                    nr4Var.a = eecVar.e;
                    nr4Var.r = al7.n("video/mp2t");
                    nr4Var.s = al7.n("application/dvbsubs");
                    nr4Var.v = Collections.singletonList(decVar.b);
                    nr4Var.d = decVar.a;
                    pvb.v(nr4Var, a0);
                    p9cVarArr[i] = a0;
                }
                return;
            default:
                eecVar.a();
                eecVar.b();
                p9c a02 = ka4Var.a0(eecVar.d, 5);
                this.g = a02;
                nr4 nr4Var2 = new nr4();
                eecVar.b();
                nr4Var2.a = eecVar.e;
                nr4Var2.r = al7.n("video/mp2t");
                nr4Var2.s = al7.n("application/id3");
                pvb.v(nr4Var2, a02);
                return;
        }
    }

    private final void a() {
    }

    private final void c() {
    }

    public vu3() {
        this.a = (byte) 1;
        this.f = new r48(10);
        this.c = -9223372036854775807L;
    }
}
