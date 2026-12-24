package defpackage;

import java.util.concurrent.locks.ReentrantLock;
public final class owb extends ng0 {
    public final ex9 i;

    public owb(ex9 ex9Var) {
        this.i = ex9Var;
    }

    @Override
    public final void d(java.nio.ByteBuffer r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.owb.d(java.nio.ByteBuffer):void");
    }

    @Override
    public final void i() {
        m();
    }

    @Override
    public final void j() {
        m();
    }

    @Override
    public final void k() {
        m();
    }

    public final void m() {
        if (isActive()) {
            s30 s30Var = this.b;
            int i = s30Var.a;
            int i2 = s30Var.b;
            int i3 = s30Var.c;
            u59 u59Var = ((ctc) this.i.f).M;
            if (u59Var != null) {
                ReentrantLock reentrantLock = u59Var.a;
                reentrantLock.lock();
                try {
                    t59 t59Var = u59Var.f;
                    if (t59Var != null && u59Var.c == i) {
                        t59Var.b = 0;
                        t59Var.i = 0;
                        t59Var.j = false;
                        t59Var.p = 0.0f;
                        t59Var.o = 0.0f;
                        t59Var.q = false;
                        t59Var.w = 0;
                        t59Var.x = null;
                        t59Var.z = Double.NEGATIVE_INFINITY;
                    } else {
                        u59Var.f = new t59(i / 512.0d);
                    }
                    u59Var.c = i;
                    u59Var.d = Math.max(1, i2);
                    u59Var.e = i3;
                    u59Var.g = 0L;
                    u59Var.k = 0;
                    u59Var.l = 0;
                    u59Var.m = 0.0d;
                    u59Var.i = Double.NaN;
                    int i4 = u59Var.h + 1;
                    u59Var.h = i4;
                    bm.g3(new cm7(u59Var, i4, (byte) 13));
                } finally {
                    reentrantLock.unlock();
                }
            }
        }
    }

    @Override
    public final s30 h(s30 s30Var) {
        return s30Var;
    }
}
