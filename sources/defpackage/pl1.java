package defpackage;

import android.util.SparseArray;
import java.util.concurrent.locks.ReentrantLock;
public final class pl1 extends zh0 {
    public final byte i;
    public final Object j;

    public pl1() {
        this.i = (byte) 0;
        this.j = new SparseArray();
    }

    @Override
    public final d50 a(d50 d50Var) {
        switch (this.i) {
            case 0:
                boolean a = jfe.a(d50Var);
                int i = d50Var.b;
                if (a) {
                    ql1 ql1Var = (ql1) ((SparseArray) this.j).get(i);
                    if (ql1Var != null) {
                        if (ql1Var.e) {
                            return d50.e;
                        }
                        return new d50(d50Var.a, ql1Var.b, d50Var.c);
                    }
                    throw new g50(pl4.p(i, "No mixing matrix set for input channel count=", ". Please call putChannelMixingMatrix() with the appropriate matrix."), d50Var);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pl1.f(java.nio.ByteBuffer):void");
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
            lb9 lb9Var = ((a1d) ((w2a) this.j).f).P;
            if (lb9Var != null) {
                ReentrantLock reentrantLock = lb9Var.a;
                reentrantLock.lock();
                try {
                    kb9 kb9Var = lb9Var.f;
                    if (kb9Var != null && lb9Var.c == i) {
                        kb9Var.b = 0;
                        kb9Var.i = 0;
                        kb9Var.j = false;
                        kb9Var.p = 0.0f;
                        kb9Var.o = 0.0f;
                        kb9Var.q = false;
                        kb9Var.w = 0;
                        kb9Var.x = null;
                        kb9Var.z = Double.NEGATIVE_INFINITY;
                    } else {
                        lb9Var.f = new kb9(i / 512.0d);
                    }
                    lb9Var.c = i;
                    lb9Var.d = Math.max(1, i2);
                    lb9Var.e = i3;
                    lb9Var.g = 0L;
                    lb9Var.k = 0;
                    lb9Var.l = 0;
                    lb9Var.m = 0.0d;
                    lb9Var.i = Double.NaN;
                    int i4 = lb9Var.h + 1;
                    lb9Var.h = i4;
                    cn.g3(new pr7(lb9Var, i4, (byte) 13));
                } finally {
                    reentrantLock.unlock();
                }
            }
        }
    }

    public pl1(w2a w2aVar) {
        this.i = (byte) 1;
        this.j = w2aVar;
    }
}
