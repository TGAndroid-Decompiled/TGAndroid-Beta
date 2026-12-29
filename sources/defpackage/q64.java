package defpackage;

import android.graphics.Bitmap;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
public final class q64 extends t2a implements jd5 {
    public static final ByteBuffer q = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
    public final et4 e;
    public final long f;
    public final AtomicLong g;
    public final ConcurrentLinkedQueue h;
    public final ConcurrentLinkedQueue i;
    public volatile boolean j;
    public long k;
    public boolean l;
    public boolean m;
    public long n;
    public xb3 o;
    public boolean p;

    public q64(et4 et4Var, d1f d1fVar, yr7 yr7Var, vn2 vn2Var, long j) {
        super(et4Var, yr7Var);
        this.e = et4Var;
        this.f = j;
        this.g = new AtomicLong();
        this.h = new ConcurrentLinkedQueue();
        this.i = new ConcurrentLinkedQueue();
        vn2Var.E(d1fVar);
    }

    @Override
    public final Surface a() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final xb3 b() {
        if (this.o == null) {
            xb3 xb3Var = (xb3) this.h.poll();
            this.o = xb3Var;
            if (!this.m) {
                if (xb3Var == null) {
                    xb3 xb3Var2 = new xb3(2, 0);
                    this.o = xb3Var2;
                    xb3Var2.c = q;
                } else {
                    long j = this.n;
                    ByteBuffer byteBuffer = xb3Var.c;
                    byteBuffer.getClass();
                    this.n = j - byteBuffer.capacity();
                }
            }
        }
        return this.o;
    }

    @Override
    public final void c(ky3 ky3Var, long j, et4 et4Var, boolean z) {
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
    public final int e(Bitmap bitmap, kv2 kv2Var) {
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
        xb3 xb3Var = this.o;
        xb3Var.getClass();
        this.o = null;
        if (xb3Var.isEndOfStream()) {
            this.j = true;
        } else {
            long j = this.k + this.f + xb3Var.e;
            xb3Var.e = j;
            if (!this.l && j >= this.g.get() + this.f) {
                this.p = true;
            }
            if (this.p) {
                xb3Var.clear();
                xb3Var.e = 0L;
                this.h.add(xb3Var);
            } else {
                this.i.add(xb3Var);
            }
        }
        if (!this.m) {
            int size = this.i.size() + this.h.size();
            long j2 = this.n;
            xb3Var.c.getClass();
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
    public final xb3 k() {
        return (xb3) this.i.peek();
    }

    @Override
    public final et4 l() {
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
        xb3 xb3Var = (xb3) this.i.remove();
        xb3Var.clear();
        xb3Var.e = 0L;
        this.h.add(xb3Var);
    }

    @Override
    public final jd5 j(ky3 ky3Var, et4 et4Var, int i) {
        return this;
    }
}
