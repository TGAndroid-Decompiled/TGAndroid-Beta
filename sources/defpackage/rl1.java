package defpackage;

import android.util.SparseArray;
import java.util.concurrent.locks.ReentrantLock;
public final class rl1 extends zh0 {
    public final byte i;
    public final Object j;

    public rl1() {
        this.i = (byte) 0;
        this.j = new SparseArray();
    }

    @Override
    public final d50 a(d50 d50Var) {
        switch (this.i) {
            case 0:
                boolean a = rge.a(d50Var);
                int i = d50Var.b;
                if (a) {
                    sl1 sl1Var = (sl1) ((SparseArray) this.j).get(i);
                    if (sl1Var != null) {
                        if (sl1Var.e) {
                            return d50.e;
                        }
                        return new d50(d50Var.a, sl1Var.b, d50Var.c);
                    }
                    throw new g50(rl4.p(i, "No mixing matrix set for input channel count=", ". Please call putChannelMixingMatrix() with the appropriate matrix."), d50Var);
                }
                throw new g50(d50Var);
            default:
                return d50Var;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl1.f(java.nio.ByteBuffer):void");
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
            d50 d50Var = this.b;
            int i = d50Var.a;
            int i2 = d50Var.b;
            int i3 = d50Var.c;
            kc9 kc9Var = ((m2d) ((x3a) this.j).f).P;
            if (kc9Var != null) {
                ReentrantLock reentrantLock = kc9Var.a;
                reentrantLock.lock();
                try {
                    jc9 jc9Var = kc9Var.f;
                    if (jc9Var != null && kc9Var.c == i) {
                        jc9Var.b = 0;
                        jc9Var.i = 0;
                        jc9Var.j = false;
                        jc9Var.p = 0.0f;
                        jc9Var.o = 0.0f;
                        jc9Var.q = false;
                        jc9Var.w = 0;
                        jc9Var.x = null;
                        jc9Var.z = Double.NEGATIVE_INFINITY;
                    } else {
                        kc9Var.f = new jc9(i / 512.0d);
                    }
                    kc9Var.c = i;
                    kc9Var.d = Math.max(1, i2);
                    kc9Var.e = i3;
                    kc9Var.g = 0L;
                    kc9Var.k = 0;
                    kc9Var.l = 0;
                    kc9Var.m = 0.0d;
                    kc9Var.i = Double.NaN;
                    int i4 = kc9Var.h + 1;
                    kc9Var.h = i4;
                    cn.g3(new ds7(kc9Var, i4, (byte) 13));
                } finally {
                    reentrantLock.unlock();
                }
            }
        }
    }

    public rl1(x3a x3aVar) {
        this.i = (byte) 1;
        this.j = x3aVar;
    }
}
