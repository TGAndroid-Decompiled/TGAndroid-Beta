package defpackage;

import android.graphics.Bitmap;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
public final class e94 extends j9a implements ng5 {
    public static final ByteBuffer q = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
    public final ew4 e;
    public final long f;
    public final AtomicLong g;
    public final ConcurrentLinkedQueue h;
    public final ConcurrentLinkedQueue i;
    public volatile boolean j;
    public long k;
    public boolean l;
    public boolean m;
    public long n;
    public xd3 o;
    public boolean p;

    public e94(ew4 ew4Var, qlc qlcVar, qw7 qw7Var, pp2 pp2Var, long j) {
        super(ew4Var, qw7Var);
        this.e = ew4Var;
        this.f = j;
        this.g = new AtomicLong();
        this.h = new ConcurrentLinkedQueue();
        this.i = new ConcurrentLinkedQueue();
        pp2Var.C(qlcVar);
    }

    @Override
    public final Surface a() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final xd3 b() {
        if (this.o == null) {
            xd3 xd3Var = (xd3) this.h.poll();
            this.o = xd3Var;
            if (!this.m) {
                if (xd3Var == null) {
                    xd3 xd3Var2 = new xd3(2, 0);
                    this.o = xd3Var2;
                    xd3Var2.c = q;
                } else {
                    long j = this.n;
                    ByteBuffer byteBuffer = xd3Var.c;
                    byteBuffer.getClass();
                    this.n = j - byteBuffer.capacity();
                }
            }
        }
        return this.o;
    }

    @Override
    public final void c(j04 j04Var, long j, ew4 ew4Var, boolean z) {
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
    public final int e(Bitmap bitmap, gx2 gx2Var) {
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
        xd3 xd3Var = this.o;
        xd3Var.getClass();
        this.o = null;
        if (xd3Var.isEndOfStream()) {
            this.j = true;
        } else {
            long j = this.k + this.f + xd3Var.e;
            xd3Var.e = j;
            if (!this.l && j >= this.g.get() + this.f) {
                this.p = true;
            }
            if (this.p) {
                xd3Var.clear();
                xd3Var.e = 0L;
                this.h.add(xd3Var);
            } else {
                this.i.add(xd3Var);
            }
        }
        if (!this.m) {
            int size = this.i.size() + this.h.size();
            long j2 = this.n;
            xd3Var.c.getClass();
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
    public final xd3 k() {
        return (xd3) this.i.peek();
    }

    @Override
    public final ew4 l() {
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
        xd3 xd3Var = (xd3) this.i.remove();
        xd3Var.clear();
        xd3Var.e = 0L;
        this.h.add(xd3Var);
    }

    @Override
    public final ng5 j(j04 j04Var, ew4 ew4Var, int i) {
        return this;
    }
}
