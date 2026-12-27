package defpackage;

import android.util.SparseArray;
import java.util.concurrent.locks.ReentrantLock;
public final class ll1 extends wh0 {
    public final byte i;
    public final Object j;

    public ll1() {
        this.i = (byte) 0;
        this.j = new SparseArray();
    }

    @Override
    public final b50 a(b50 b50Var) {
        switch (this.i) {
            case 0:
                boolean a = yzf.a(b50Var);
                int i = b50Var.b;
                if (a) {
                    ml1 ml1Var = (ml1) ((SparseArray) this.j).get(i);
                    if (ml1Var != null) {
                        if (ml1Var.e) {
                            return b50.e;
                        }
                        return new b50(b50Var.a, ml1Var.b, b50Var.c);
                    }
                    throw new e50(kl4.p(i, "No mixing matrix set for input channel count=", ". Please call putChannelMixingMatrix() with the appropriate matrix."), b50Var);
                }
                throw new e50(b50Var);
            default:
                return b50Var;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ll1.f(java.nio.ByteBuffer):void");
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
            b50 b50Var = this.b;
            int i = b50Var.a;
            int i2 = b50Var.b;
            int i3 = b50Var.c;
            gc9 gc9Var = ((rle) ((q3a) this.j).f).P;
            if (gc9Var != null) {
                ReentrantLock reentrantLock = gc9Var.a;
                reentrantLock.lock();
                try {
                    fc9 fc9Var = gc9Var.f;
                    if (fc9Var != null && gc9Var.c == i) {
                        fc9Var.b = 0;
                        fc9Var.i = 0;
                        fc9Var.j = false;
                        fc9Var.p = 0.0f;
                        fc9Var.o = 0.0f;
                        fc9Var.q = false;
                        fc9Var.w = 0;
                        fc9Var.x = null;
                        fc9Var.z = Double.NEGATIVE_INFINITY;
                    } else {
                        gc9Var.f = new fc9(i / 512.0d);
                    }
                    gc9Var.c = i;
                    gc9Var.d = Math.max(1, i2);
                    gc9Var.e = i3;
                    gc9Var.g = 0L;
                    gc9Var.k = 0;
                    gc9Var.l = 0;
                    gc9Var.m = 0.0d;
                    gc9Var.i = Double.NaN;
                    int i4 = gc9Var.h + 1;
                    gc9Var.h = i4;
                    an.h3(new xr7(gc9Var, i4, (byte) 13));
                } finally {
                    reentrantLock.unlock();
                }
            }
        }
    }

    public ll1(q3a q3aVar) {
        this.i = (byte) 1;
        this.j = q3aVar;
    }
}
