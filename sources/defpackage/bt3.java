package defpackage;

import java.util.Collections;
import java.util.List;
public final class bt3 implements mv3 {
    public final byte a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public final Object f;
    public Object g;

    public bt3(List list) {
        this.a = (byte) 0;
        this.f = list;
        this.g = new v5c[list.size()];
        this.c = -9223372036854775807L;
    }

    @Override
    public final void b(i18 i18Var) {
        v5c[] v5cVarArr;
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (i18Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (i18Var.A() != 32) {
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
                        if (i18Var.a() == 0) {
                            z = false;
                        } else {
                            if (i18Var.A() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                            return;
                        }
                    }
                    int i = i18Var.b;
                    int a = i18Var.a();
                    for (v5c v5cVar : (v5c[]) this.g) {
                        i18Var.N(i);
                        v5cVar.e(a, i18Var);
                    }
                    this.e += a;
                    return;
                }
                return;
            default:
                i18 i18Var2 = (i18) this.f;
                ((v5c) this.g).getClass();
                if (this.b) {
                    int a2 = i18Var.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int min = Math.min(a2, 10 - i2);
                        System.arraycopy(i18Var.a, i18Var.b, i18Var2.a, this.e, min);
                        if (this.e + min == 10) {
                            i18Var2.N(0);
                            if (73 == i18Var2.A() && 68 == i18Var2.A() && 51 == i18Var2.A()) {
                                i18Var2.O(3);
                                this.d = i18Var2.z() + 10;
                            } else {
                                xjd.f("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                                return;
                            }
                        }
                    }
                    int min2 = Math.min(a2, this.d - this.e);
                    ((v5c) this.g).e(min2, i18Var);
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
                    u0f.p(z);
                    for (v5c v5cVar : (v5c[]) this.g) {
                        v5cVar.a(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                    return;
                }
                return;
            default:
                ((v5c) this.g).getClass();
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    if (this.c == -9223372036854775807L) {
                        z = false;
                    }
                    u0f.p(z);
                    ((v5c) this.g).a(this.c, 1, this.d, 0, null);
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
    public final void h(r84 r84Var, iac iacVar) {
        switch (this.a) {
            case 0:
                v5c[] v5cVarArr = (v5c[]) this.g;
                for (int i = 0; i < v5cVarArr.length; i++) {
                    hac hacVar = (hac) ((List) this.f).get(i);
                    iacVar.a();
                    iacVar.b();
                    v5c e0 = r84Var.e0(iacVar.d, 3);
                    mp4 mp4Var = new mp4();
                    iacVar.b();
                    mp4Var.a = iacVar.e;
                    mp4Var.r = oi7.n("video/mp2t");
                    mp4Var.s = oi7.n("application/dvbsubs");
                    mp4Var.v = Collections.singletonList(hacVar.b);
                    mp4Var.d = hacVar.a;
                    irb.w(mp4Var, e0);
                    v5cVarArr[i] = e0;
                }
                return;
            default:
                iacVar.a();
                iacVar.b();
                v5c e02 = r84Var.e0(iacVar.d, 5);
                this.g = e02;
                mp4 mp4Var2 = new mp4();
                iacVar.b();
                mp4Var2.a = iacVar.e;
                mp4Var2.r = oi7.n("video/mp2t");
                mp4Var2.s = oi7.n("application/id3");
                irb.w(mp4Var2, e02);
                return;
        }
    }

    private final void a() {
    }

    private final void c() {
    }

    public bt3() {
        this.a = (byte) 1;
        this.f = new i18(10);
        this.c = -9223372036854775807L;
    }
}
