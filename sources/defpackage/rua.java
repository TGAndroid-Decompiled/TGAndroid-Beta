package defpackage;

import java.util.List;
public final class rua implements la4 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public na4 f;
    public dac g;

    public rua(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override
    public final int b(ma4 ma4Var, e31 e31Var) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            xpb.b();
            return 0;
        }
        dac dacVar = this.g;
        dacVar.getClass();
        int f = dacVar.f(ma4Var, 1024, true);
        if (f == -1) {
            this.e = (byte) 2;
            this.g.a(0L, 1, this.d, 0, null);
            this.d = 0;
            return 0;
        }
        this.d += f;
        return 0;
    }

    @Override
    public final boolean c(ma4 ma4Var) {
        boolean z;
        int i = this.b;
        int i2 = this.a;
        if (i2 != -1 && i != -1) {
            z = true;
        } else {
            z = false;
        }
        g5f.p(z);
        o58 o58Var = new o58(i);
        ((kd3) ma4Var).d(o58Var.a, 0, i, false);
        if (o58Var.H() == i2) {
            return true;
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        if (j != 0 && this.e != 1) {
            return;
        }
        this.e = (byte) 1;
        this.d = 0;
    }

    @Override
    public final List e() {
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override
    public final void f(na4 na4Var) {
        this.f = na4Var;
        dac o0 = na4Var.o0(1024, 4);
        this.g = o0;
        rr4 rr4Var = new rr4();
        String str = this.c;
        rr4Var.r = tl7.n(str);
        rr4Var.s = tl7.n(str);
        gwb.v(rr4Var, o0);
        this.f.B();
        this.f.Q0(new Object());
        this.e = (byte) 1;
    }

    @Override
    public final la4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
