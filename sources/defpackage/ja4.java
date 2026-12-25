package defpackage;

import android.graphics.Bitmap;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
public final class ja4 extends x9a implements qh5 {
    public static final ByteBuffer q = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
    public final gx4 e;
    public final long f;
    public final AtomicLong g;
    public final ConcurrentLinkedQueue h;
    public final ConcurrentLinkedQueue i;
    public volatile boolean j;
    public long k;
    public boolean l;
    public boolean m;
    public long n;
    public ze3 o;
    public boolean p;

    public ja4(gx4 gx4Var, mmc mmcVar, nx7 nx7Var, pq2 pq2Var, long j) {
        super(gx4Var, nx7Var);
        this.e = gx4Var;
        this.f = j;
        this.g = new AtomicLong();
        this.h = new ConcurrentLinkedQueue();
        this.i = new ConcurrentLinkedQueue();
        pq2Var.C(mmcVar);
    }

    @Override
    public final Surface a() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final ze3 b() {
        if (this.o == null) {
            ze3 ze3Var = (ze3) this.h.poll();
            this.o = ze3Var;
            if (!this.m) {
                if (ze3Var == null) {
                    ze3 ze3Var2 = new ze3(2, 0);
                    this.o = ze3Var2;
                    ze3Var2.c = q;
                } else {
                    long j = this.n;
                    ByteBuffer byteBuffer = ze3Var.c;
                    byteBuffer.getClass();
                    this.n = j - byteBuffer.capacity();
                }
            }
        }
        return this.o;
    }

    @Override
    public final void c(o14 o14Var, long j, gx4 gx4Var, boolean z) {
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
    public final int e(Bitmap bitmap, hy2 hy2Var) {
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
        ze3 ze3Var = this.o;
        ze3Var.getClass();
        this.o = null;
        if (ze3Var.isEndOfStream()) {
            this.j = true;
        } else {
            long j = this.k + this.f + ze3Var.e;
            ze3Var.e = j;
            if (!this.l && j >= this.g.get() + this.f) {
                this.p = true;
            }
            if (this.p) {
                ze3Var.clear();
                ze3Var.e = 0L;
                this.h.add(ze3Var);
            } else {
                this.i.add(ze3Var);
            }
        }
        if (!this.m) {
            int size = this.i.size() + this.h.size();
            long j2 = this.n;
            ze3Var.c.getClass();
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
    public final ze3 k() {
        return (ze3) this.i.peek();
    }

    @Override
    public final gx4 l() {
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
        ze3 ze3Var = (ze3) this.i.remove();
        ze3Var.clear();
        ze3Var.e = 0L;
        this.h.add(ze3Var);
    }

    @Override
    public final qh5 j(o14 o14Var, gx4 gx4Var, int i) {
        return this;
    }
}
