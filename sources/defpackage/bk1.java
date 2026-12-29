package defpackage;

import android.util.SparseArray;
import java.util.concurrent.locks.ReentrantLock;
public final class bk1 extends dh0 {
    public final byte i;
    public final Object j;

    public bk1() {
        this.i = (byte) 0;
        this.j = new SparseArray();
    }

    @Override
    public final m40 a(m40 m40Var) {
        switch (this.i) {
            case 0:
                boolean a = dug.a(m40Var);
                int i = m40Var.b;
                if (a) {
                    ck1 ck1Var = (ck1) ((SparseArray) this.j).get(i);
                    if (ck1Var != null) {
                        if (ck1Var.e) {
                            return m40.e;
                        }
                        return new m40(m40Var.a, ck1Var.b, m40Var.c);
                    }
                    throw new p40(sh4.p(i, "No mixing matrix set for input channel count=", ". Please call putChannelMixingMatrix() with the appropriate matrix."), m40Var);
                }
                throw new p40(m40Var);
            default:
                return m40Var;
        }
    }

    @Override
    public final void b() {
        switch (this.i) {
            case 1:
                m();
                return;
            default:
                return;
        }
    }

    @Override
    public final void f(java.nio.ByteBuffer r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bk1.f(java.nio.ByteBuffer):void");
    }

    @Override
    public final void j() {
        switch (this.i) {
            case 1:
                m();
                return;
            default:
                return;
        }
    }

    @Override
    public final void k() {
        switch (this.i) {
            case 1:
                m();
                return;
            default:
                return;
        }
    }

    public final void m() {
        if (isActive()) {
            m40 m40Var = this.b;
            int i = m40Var.a;
            int i2 = m40Var.b;
            int i3 = m40Var.c;
            d59 d59Var = ((yff) ((cw9) this.j).f).P;
            if (d59Var != null) {
                ReentrantLock reentrantLock = d59Var.a;
                reentrantLock.lock();
                try {
                    c59 c59Var = d59Var.f;
                    if (c59Var != null && d59Var.c == i) {
                        c59Var.b = 0;
                        c59Var.i = 0;
                        c59Var.j = false;
                        c59Var.p = 0.0f;
                        c59Var.o = 0.0f;
                        c59Var.q = false;
                        c59Var.w = 0;
                        c59Var.x = null;
                        c59Var.z = Double.NEGATIVE_INFINITY;
                    } else {
                        d59Var.f = new c59(i / 512.0d);
                    }
                    d59Var.c = i;
                    d59Var.d = Math.max(1, i2);
                    d59Var.e = i3;
                    d59Var.g = 0L;
                    d59Var.k = 0;
                    d59Var.l = 0;
                    d59Var.m = 0.0d;
                    d59Var.i = Double.NaN;
                    int i4 = d59Var.h + 1;
                    d59Var.h = i4;
                    nm.h3(new yl7(d59Var, i4, (byte) 13));
                } finally {
                    reentrantLock.unlock();
                }
            }
        }
    }

    public bk1(cw9 cw9Var) {
        this.i = (byte) 1;
        this.j = cw9Var;
    }
}
