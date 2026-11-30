package defpackage;

import java.util.List;
public final class kb implements n84 {
    public final int a;
    public final b08 d;
    public final be1 e;
    public p84 f;
    public long g;
    public boolean j;
    public boolean k;
    public boolean l;
    public final lb b = new lb(0, null, "audio/mp4a-latm", true);
    public final b08 c = new b08(2048);
    public int i = -1;
    public long h = -1;

    public kb(int i) {
        this.a = i;
        b08 b08Var = new b08(10);
        this.d = b08Var;
        byte[] bArr = b08Var.a;
        this.e = new be1(bArr.length, bArr);
    }

    @Override
    public final int b(defpackage.o84 r20, defpackage.w11 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kb.b(o84, w11):int");
    }

    @Override
    public final boolean c(o84 o84Var) {
        lb3 lb3Var = (lb3) o84Var;
        int g = g(lb3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            b08 b08Var = this.d;
            lb3Var.d(b08Var.a, 0, 2, false);
            b08Var.N(0);
            if ((b08Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                lb3Var.d(b08Var.a, 0, 4, false);
                be1 be1Var = this.e;
                be1Var.l(14);
                int f = be1Var.f(13);
                if (f <= 6) {
                    i++;
                    lb3Var.f = 0;
                    lb3Var.a(i, false);
                } else {
                    lb3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                lb3Var.f = 0;
                lb3Var.a(i, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i - g < 8192);
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        this.k = false;
        this.b.d();
        this.g = j2;
    }

    @Override
    public final List e() {
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override
    public final void f(p84 p84Var) {
        this.f = p84Var;
        this.b.h(p84Var, new b9c(0, 1));
        p84Var.D();
    }

    public final int g(lb3 lb3Var) {
        int i = 0;
        while (true) {
            b08 b08Var = this.d;
            lb3Var.d(b08Var.a, 0, 10, false);
            b08Var.N(0);
            if (b08Var.D() != 4801587) {
                break;
            }
            b08Var.O(3);
            int z = b08Var.z();
            i += z + 10;
            lb3Var.a(z, false);
        }
        lb3Var.f = 0;
        lb3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override
    public final n84 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
