package defpackage;

import java.util.List;
public final class eqa implements p84 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public r84 f;
    public v5c g;

    public eqa(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override
    public final int b(q84 q84Var, w11 w11Var) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            llb.c();
            return 0;
        }
        v5c v5cVar = this.g;
        v5cVar.getClass();
        int f = v5cVar.f(q84Var, 1024, true);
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
    public final boolean c(q84 q84Var) {
        boolean z;
        int i = this.b;
        int i2 = this.a;
        if (i2 != -1 && i != -1) {
            z = true;
        } else {
            z = false;
        }
        u0f.p(z);
        i18 i18Var = new i18(i);
        ((ob3) q84Var).d(i18Var.a, 0, i, false);
        if (i18Var.H() == i2) {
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
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override
    public final void f(r84 r84Var) {
        this.f = r84Var;
        v5c e0 = r84Var.e0(1024, 4);
        this.g = e0;
        mp4 mp4Var = new mp4();
        String str = this.c;
        mp4Var.r = oi7.n(str);
        mp4Var.s = oi7.n(str);
        irb.w(mp4Var, e0);
        this.f.C();
        this.f.m0(new Object());
        this.e = (byte) 1;
    }

    @Override
    public final p84 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
