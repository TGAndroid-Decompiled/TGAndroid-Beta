package defpackage;

import android.util.SparseArray;
import java.util.concurrent.locks.ReentrantLock;
public final class ak1 extends dh0 {
    public final byte i;
    public final Object j;

    public ak1() {
        this.i = (byte) 0;
        this.j = new SparseArray();
    }

    @Override
    public final m40 a(m40 m40Var) {
        switch (this.i) {
            case 0:
                boolean a = jqg.a(m40Var);
                int i = m40Var.b;
                if (a) {
                    bk1 bk1Var = (bk1) ((SparseArray) this.j).get(i);
                    if (bk1Var != null) {
                        if (bk1Var.e) {
                            return m40.e;
                        }
                        return new m40(m40Var.a, bk1Var.b, m40Var.c);
                    }
                    throw new p40(rh4.p(i, "No mixing matrix set for input channel count=", ". Please call putChannelMixingMatrix() with the appropriate matrix."), m40Var);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ak1.f(java.nio.ByteBuffer):void");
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
            l39 l39Var = ((ccf) ((iu9) this.j).f).P;
            if (l39Var != null) {
                ReentrantLock reentrantLock = l39Var.a;
                reentrantLock.lock();
                try {
                    k39 k39Var = l39Var.f;
                    if (k39Var != null && l39Var.c == i) {
                        k39Var.b = 0;
                        k39Var.i = 0;
                        k39Var.j = false;
                        k39Var.p = 0.0f;
                        k39Var.o = 0.0f;
                        k39Var.q = false;
                        k39Var.w = 0;
                        k39Var.x = null;
                        k39Var.z = Double.NEGATIVE_INFINITY;
                    } else {
                        l39Var.f = new k39(i / 512.0d);
                    }
                    l39Var.c = i;
                    l39Var.d = Math.max(1, i2);
                    l39Var.e = i3;
                    l39Var.g = 0L;
                    l39Var.k = 0;
                    l39Var.l = 0;
                    l39Var.m = 0.0d;
                    l39Var.i = Double.NaN;
                    int i4 = l39Var.h + 1;
                    l39Var.h = i4;
                    nm.h3(new sk7(l39Var, i4, (byte) 13));
                } finally {
                    reentrantLock.unlock();
                }
            }
        }
    }

    public ak1(iu9 iu9Var) {
        this.i = (byte) 1;
        this.j = iu9Var;
    }
}
