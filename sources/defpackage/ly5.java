package defpackage;

import j$.util.Objects;
import java.util.List;
public final class ly5 implements h94 {
    public j94 b;
    public byte c;
    public int d;
    public int e;
    public sj7 g;
    public kc3 h;
    public gi2 i;
    public dk7 j;
    public final n08 a = new n08(2);
    public long f = -1;

    @Override
    public final int b(defpackage.i94 r26, defpackage.v21 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ly5.b(i94, v21):int");
    }

    @Override
    public final boolean c(i94 i94Var) {
        String v;
        n08 n08Var = this.a;
        n08Var.K(2);
        ((kc3) i94Var).d(n08Var.a, 0, 2, false);
        if (n08Var.H() == 65496) {
            while (true) {
                kc3 kc3Var = (kc3) i94Var;
                n08Var.K(2);
                kc3Var.d(n08Var.a, 0, 2, false);
                int H = n08Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                n08Var.K(2);
                kc3Var.d(n08Var.a, 0, 2, false);
                int H2 = n08Var.H() - 2;
                if (H2 < 0) {
                    break;
                } else if (this.d != 65505) {
                    kc3Var.a(H2, false);
                } else {
                    n08Var.K(H2);
                    kc3Var.d(n08Var.a, 0, H2, false);
                    if (Objects.equals(n08Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = n08Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(tld.a[i] + "=\"1\"")) {
                                return true;
                            }
                        }
                        continue;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        if (j == 0) {
            this.c = (byte) 0;
            this.j = null;
        } else if (this.c == 5) {
            dk7 dk7Var = this.j;
            dk7Var.getClass();
            dk7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override
    public final void f(j94 j94Var) {
        this.b = j94Var;
    }

    public final void g() {
        j94 j94Var = this.b;
        j94Var.getClass();
        j94Var.B();
        this.b.m0(new qd0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override
    public final void release() {
        dk7 dk7Var = this.j;
        if (dk7Var != null) {
            dk7Var.getClass();
        }
    }

    @Override
    public final h94 a() {
        return this;
    }
}
