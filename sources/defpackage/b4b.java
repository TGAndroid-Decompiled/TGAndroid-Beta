package defpackage;

import java.util.List;
public final class b4b implements pe4 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public re4 f;
    public rkc g;

    public b4b(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override
    public final int b(qe4 qe4Var, w31 w31Var) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            wzb.a();
            return 0;
        }
        rkc rkcVar = this.g;
        rkcVar.getClass();
        int f = rkcVar.f(qe4Var, 1024, true);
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
    public final boolean c(qe4 qe4Var) {
        boolean z;
        int i = this.b;
        int i2 = this.a;
        if (i2 != -1 && i != -1) {
            z = true;
        } else {
            z = false;
        }
        nif.q(z);
        jd8 jd8Var = new jd8(i);
        ((tf3) qe4Var).l(jd8Var.a, 0, i, false);
        if (jd8Var.H() == i2) {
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
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override
    public final void f(re4 re4Var) {
        this.f = re4Var;
        rkc I1 = re4Var.I1(1024, 4);
        this.g = I1;
        dw4 dw4Var = new dw4();
        String str = this.c;
        dw4Var.r = ns7.n(str);
        dw4Var.s = ns7.n(str);
        cyb.t(dw4Var, I1);
        this.f.E0();
        this.f.S1(new Object());
        this.e = (byte) 1;
    }

    @Override
    public final pe4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
