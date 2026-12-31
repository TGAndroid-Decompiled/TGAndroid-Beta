package defpackage;

import android.graphics.Bitmap;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
public final class s44 extends vw9 implements pa5 {
    public static final ByteBuffer q = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
    public final qq4 e;
    public final long f;
    public final AtomicLong g;
    public final ConcurrentLinkedQueue h;
    public final ConcurrentLinkedQueue i;
    public volatile boolean j;
    public long k;
    public boolean l;
    public boolean m;
    public long n;
    public ia3 o;
    public boolean p;

    public s44(qq4 qq4Var, n9f n9fVar, tn7 tn7Var, hm2 hm2Var, long j) {
        super(qq4Var, tn7Var);
        this.e = qq4Var;
        this.f = j;
        this.g = new AtomicLong();
        this.h = new ConcurrentLinkedQueue();
        this.i = new ConcurrentLinkedQueue();
        hm2Var.H(n9fVar);
    }

    @Override
    public final Surface a() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final ia3 b() {
        if (this.o == null) {
            ia3 ia3Var = (ia3) this.h.poll();
            this.o = ia3Var;
            if (!this.m) {
                if (ia3Var == null) {
                    ia3 ia3Var2 = new ia3(2, 0);
                    this.o = ia3Var2;
                    ia3Var2.c = q;
                } else {
                    long j = this.n;
                    ByteBuffer byteBuffer = ia3Var.c;
                    byteBuffer.getClass();
                    this.n = j - byteBuffer.capacity();
                }
            }
        }
        return this.o;
    }

    @Override
    public final void c(tw3 tw3Var, long j, qq4 qq4Var, boolean z) {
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
    public final int e(Bitmap bitmap, vt2 vt2Var) {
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
        ia3 ia3Var = this.o;
        ia3Var.getClass();
        this.o = null;
        if (ia3Var.isEndOfStream()) {
            this.j = true;
        } else {
            long j = this.k + this.f + ia3Var.e;
            ia3Var.e = j;
            if (!this.l && j >= this.g.get() + this.f) {
                this.p = true;
            }
            if (this.p) {
                ia3Var.clear();
                ia3Var.e = 0L;
                this.h.add(ia3Var);
            } else {
                this.i.add(ia3Var);
            }
        }
        if (!this.m) {
            int size = this.i.size() + this.h.size();
            long j2 = this.n;
            ia3Var.c.getClass();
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
    public final ia3 k() {
        return (ia3) this.i.peek();
    }

    @Override
    public final qq4 l() {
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
        ia3 ia3Var = (ia3) this.i.remove();
        ia3Var.clear();
        ia3Var.e = 0L;
        this.h.add(ia3Var);
    }

    @Override
    public final pa5 j(tw3 tw3Var, qq4 qq4Var, int i) {
        return this;
    }
}
