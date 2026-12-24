package defpackage;

import android.graphics.Bitmap;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
public final class la4 extends xaa implements uh5 {
    public static final ByteBuffer q = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
    public final ix4 e;
    public final long f;
    public final AtomicLong g;
    public final ConcurrentLinkedQueue h;
    public final ConcurrentLinkedQueue i;
    public volatile boolean j;
    public long k;
    public boolean l;
    public boolean m;
    public long n;
    public bf3 o;
    public boolean p;

    public la4(ix4 ix4Var, unc uncVar, by7 by7Var, rq2 rq2Var, long j) {
        super(ix4Var, by7Var);
        this.e = ix4Var;
        this.f = j;
        this.g = new AtomicLong();
        this.h = new ConcurrentLinkedQueue();
        this.i = new ConcurrentLinkedQueue();
        rq2Var.C(uncVar);
    }

    @Override
    public final Surface a() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final bf3 b() {
        if (this.o == null) {
            bf3 bf3Var = (bf3) this.h.poll();
            this.o = bf3Var;
            if (!this.m) {
                if (bf3Var == null) {
                    bf3 bf3Var2 = new bf3(2, 0);
                    this.o = bf3Var2;
                    bf3Var2.c = q;
                } else {
                    long j = this.n;
                    ByteBuffer byteBuffer = bf3Var.c;
                    byteBuffer.getClass();
                    this.n = j - byteBuffer.capacity();
                }
            }
        }
        return this.o;
    }

    @Override
    public final void c(q14 q14Var, long j, ix4 ix4Var, boolean z) {
        AtomicLong atomicLong = this.g;
        this.k = atomicLong.get();
        this.l = z;
        atomicLong.addAndGet(j);
        this.p = false;
    }

    @Override
    public final int d() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final int e(Bitmap bitmap, jy2 jy2Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void f() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean g() {
        ByteBuffer byteBuffer;
        boolean z;
        bf3 bf3Var = this.o;
        bf3Var.getClass();
        this.o = null;
        if (bf3Var.isEndOfStream()) {
            this.j = true;
        } else {
            long j = this.k + this.f + bf3Var.e;
            bf3Var.e = j;
            if (!this.l && j >= this.g.get() + this.f) {
                this.p = true;
            }
            if (this.p) {
                bf3Var.clear();
                bf3Var.e = 0L;
                this.h.add(bf3Var);
            } else {
                this.i.add(bf3Var);
            }
        }
        if (!this.m) {
            int size = this.i.size() + this.h.size();
            long j2 = this.n;
            bf3Var.c.getClass();
            long capacity = j2 + byteBuffer.capacity();
            this.n = capacity;
            if (size >= 10 && (size >= 200 || capacity >= 2097152)) {
                z = true;
            } else {
                z = false;
            }
            this.m = z;
        }
        return true;
    }

    @Override
    public final boolean h(long j) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final bf3 k() {
        return (bf3) this.i.peek();
    }

    @Override
    public final ix4 l() {
        return this.e;
    }

    @Override
    public final boolean m() {
        if (this.j && this.i.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override
    public final void p() {
        bf3 bf3Var = (bf3) this.i.remove();
        bf3Var.clear();
        bf3Var.e = 0L;
        this.h.add(bf3Var);
    }

    @Override
    public final uh5 j(q14 q14Var, ix4 ix4Var, int i) {
        return this;
    }
}
