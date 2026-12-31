package defpackage;

import android.util.SparseArray;
import java.util.concurrent.locks.ReentrantLock;
public final class kj1 extends xg0 {
    public final byte i;
    public final Object j;

    public kj1() {
        this.i = (byte) 0;
        this.j = new SparseArray();
    }

    @Override
    public final h40 a(h40 h40Var) {
        switch (this.i) {
            case 0:
                boolean a = s1h.a(h40Var);
                int i = h40Var.b;
                if (a) {
                    lj1 lj1Var = (lj1) ((SparseArray) this.j).get(i);
                    if (lj1Var != null) {
                        if (lj1Var.e) {
                            return h40.e;
                        }
                        return new h40(h40Var.a, lj1Var.b, h40Var.c);
                    }
                    throw new k40(of4.q(i, "No mixing matrix set for input channel count=", ". Please call putChannelMixingMatrix() with the appropriate matrix."), h40Var);
                }
                throw new k40(h40Var);
            default:
                return h40Var;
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
    public final void c() {
        switch (this.i) {
            case 1:
                m();
                return;
            default:
                return;
        }
    }

    @Override
    public final void g(java.nio.ByteBuffer r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kj1.g(java.nio.ByteBuffer):void");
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
            h40 h40Var = this.b;
            int i = h40Var.a;
            int i2 = h40Var.b;
            int i3 = h40Var.c;
            xz8 xz8Var = ((bof) ((dq9) this.j).f).P;
            if (xz8Var != null) {
                ReentrantLock reentrantLock = xz8Var.a;
                reentrantLock.lock();
                try {
                    wz8 wz8Var = xz8Var.f;
                    if (wz8Var != null && xz8Var.c == i) {
                        wz8Var.b = 0;
                        wz8Var.i = 0;
                        wz8Var.j = false;
                        wz8Var.p = 0.0f;
                        wz8Var.o = 0.0f;
                        wz8Var.q = false;
                        wz8Var.w = 0;
                        wz8Var.x = null;
                        wz8Var.z = Double.NEGATIVE_INFINITY;
                    } else {
                        xz8Var.f = new wz8(i / 512.0d);
                    }
                    xz8Var.c = i;
                    xz8Var.d = Math.max(1, i2);
                    xz8Var.e = i3;
                    xz8Var.g = 0L;
                    xz8Var.k = 0;
                    xz8Var.l = 0;
                    xz8Var.m = 0.0d;
                    xz8Var.i = Double.NaN;
                    int i4 = xz8Var.h + 1;
                    xz8Var.h = i4;
                    pm.h3(new uh7(xz8Var, i4, (byte) 13));
                } finally {
                    reentrantLock.unlock();
                }
            }
        }
    }

    public kj1(dq9 dq9Var) {
        this.i = (byte) 1;
        this.j = dq9Var;
    }
}
