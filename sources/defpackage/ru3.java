package defpackage;

import java.util.Collections;
import java.util.List;
public final class ru3 implements fx3 {
    public final byte a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public final Object f;
    public Object g;

    public ru3(List list) {
        this.a = (byte) 0;
        this.f = list;
        this.g = new j9c[list.size()];
        this.c = -9223372036854775807L;
    }

    @Override
    public final void b(l48 l48Var) {
        j9c[] j9cVarArr;
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (l48Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (l48Var.A() != 32) {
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
                        if (l48Var.a() == 0) {
                            z = false;
                        } else {
                            if (l48Var.A() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                            return;
                        }
                    }
                    int i = l48Var.b;
                    int a = l48Var.a();
                    for (j9c j9cVar : (j9c[]) this.g) {
                        l48Var.N(i);
                        j9cVar.e(a, l48Var);
                    }
                    this.e += a;
                    return;
                }
                return;
            default:
                l48 l48Var2 = (l48) this.f;
                ((j9c) this.g).getClass();
                if (this.b) {
                    int a2 = l48Var.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int min = Math.min(a2, 10 - i2);
                        System.arraycopy(l48Var.a, l48Var.b, l48Var2.a, this.e, min);
                        if (this.e + min == 10) {
                            l48Var2.N(0);
                            if (73 == l48Var2.A() && 68 == l48Var2.A() && 51 == l48Var2.A()) {
                                l48Var2.O(3);
                                this.d = l48Var2.z() + 10;
                            } else {
                                qnd.f("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                                return;
                            }
                        }
                    }
                    int min2 = Math.min(a2, this.d - this.e);
                    ((j9c) this.g).e(min2, l48Var);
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
                    q4f.p(z);
                    for (j9c j9cVar : (j9c[]) this.g) {
                        j9cVar.a(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                    return;
                }
                return;
            default:
                ((j9c) this.g).getClass();
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    if (this.c == -9223372036854775807L) {
                        z = false;
                    }
                    q4f.p(z);
                    ((j9c) this.g).a(this.c, 1, this.d, 0, null);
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
    public final void h(ga4 ga4Var, ydc ydcVar) {
        switch (this.a) {
            case 0:
                j9c[] j9cVarArr = (j9c[]) this.g;
                for (int i = 0; i < j9cVarArr.length; i++) {
                    xdc xdcVar = (xdc) ((List) this.f).get(i);
                    ydcVar.a();
                    ydcVar.b();
                    j9c e0 = ga4Var.e0(ydcVar.d, 3);
                    lr4 lr4Var = new lr4();
                    ydcVar.b();
                    lr4Var.a = ydcVar.e;
                    lr4Var.r = uk7.n("video/mp2t");
                    lr4Var.s = uk7.n("application/dvbsubs");
                    lr4Var.v = Collections.singletonList(xdcVar.b);
                    lr4Var.d = xdcVar.a;
                    wub.w(lr4Var, e0);
                    j9cVarArr[i] = e0;
                }
                return;
            default:
                ydcVar.a();
                ydcVar.b();
                j9c e02 = ga4Var.e0(ydcVar.d, 5);
                this.g = e02;
                lr4 lr4Var2 = new lr4();
                ydcVar.b();
                lr4Var2.a = ydcVar.e;
                lr4Var2.r = uk7.n("video/mp2t");
                lr4Var2.s = uk7.n("application/id3");
                wub.w(lr4Var2, e02);
                return;
        }
    }

    private final void a() {
    }

    private final void c() {
    }

    public ru3() {
        this.a = (byte) 1;
        this.f = new l48(10);
        this.c = -9223372036854775807L;
    }
}
