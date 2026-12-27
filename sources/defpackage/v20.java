package defpackage;

import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
public final class v20 implements lh5 {
    public final b50 a;
    public final ConcurrentLinkedQueue b;
    public final ConcurrentLinkedQueue c;
    public final ConcurrentLinkedQueue d;
    public final AtomicLong e;
    public final s3b f;
    public a50 g;
    public a50 h;
    public boolean i;
    public boolean j;
    public long k;
    public boolean l;
    public boolean m;
    public boolean n;

    public v20(b50 b50Var, l14 l14Var, cx4 cx4Var) {
        boolean z;
        b50 b50Var2 = new b50(cx4Var);
        if (b50Var2.c == -1 || b50Var2.a == -1 || b50Var2.b == -1) {
            z = false;
        } else {
            z = true;
        }
        i4h.e(b50Var2, z);
        this.b = new ConcurrentLinkedQueue();
        ByteBuffer order = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
        for (int i = 0; i < 10; i++) {
            te3 te3Var = new te3(2, 0);
            te3Var.c = order;
            this.b.add(te3Var);
        }
        this.c = new ConcurrentLinkedQueue();
        this.d = new ConcurrentLinkedQueue();
        ?? obj = new Object();
        b50 b50Var3 = b50.e;
        obj.d = b50Var3;
        obj.e = b50Var3;
        obj.b = -9223372036854775807L;
        obj.c = -9223372036854775807L;
        ByteBuffer byteBuffer = f50.a;
        obj.f = byteBuffer;
        obj.g = byteBuffer;
        obj.h = byteBuffer;
        this.f = obj;
        a50 a50Var = new a50(l14Var.h);
        this.g = a50Var;
        b50 a = a50Var.a(b50Var2);
        a50 a50Var2 = this.g;
        d50 d50Var = d50.d;
        a50Var2.b(d50Var);
        a50 i2 = i(l14Var, cx4Var.m, a, b50Var, obj);
        this.h = i2;
        i2.b(d50Var);
        b50 b50Var4 = this.h.d;
        this.a = b50Var4;
        i4h.e(b50Var4, b50Var4.c == 2);
        this.e = new AtomicLong(-9223372036854775807L);
        this.k = -9223372036854775807L;
    }

    public static a50 i(l14 l14Var, mt7 mt7Var, b50 b50Var, b50 b50Var2, s3b s3bVar) {
        int i;
        ?? m06Var = new m06(4);
        m06Var.c(s3bVar);
        l14Var.getClass();
        m06Var.d(l14Var.f.a);
        int i2 = b50Var2.a;
        int i3 = b50Var2.b;
        if (i2 != -1) {
            boolean z = false;
            k7b k7bVar = new k7b(false);
            if (i2 == -1 || i2 > 0) {
                z = true;
            }
            i4h.f(z);
            k7bVar.c = i2;
            m06Var.c(k7bVar);
        }
        if (i3 == 1 || i3 == 2) {
            ll1 ll1Var = new ll1();
            SparseArray sparseArray = (SparseArray) ll1Var.j;
            ml1 a = ml1.a(1, i3);
            sparseArray.put(a.a, a);
            ml1 a2 = ml1.a(2, i3);
            sparseArray.put(a2.a, a2);
            m06Var.c(ll1Var);
        }
        a50 a50Var = new a50(m06Var.g());
        b50 a3 = a50Var.a(b50Var);
        if ((i2 != -1 && i2 != a3.a) || ((i3 != -1 && i3 != a3.b) || ((i = b50Var2.c) != -1 && i != a3.c))) {
            throw new e50("Audio can not be modified to match downstream format", b50Var);
        }
        return a50Var;
    }

    @Override
    public final Surface a() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final te3 b() {
        i4h.q(!this.m);
        if (!this.d.isEmpty()) {
            return null;
        }
        return (te3) this.b.peek();
    }

    @Override
    public final void c(l14 l14Var, long j, cx4 cx4Var, boolean z) {
        boolean z2 = true;
        i4h.q(!this.m);
        if (cx4Var == null) {
            if (j == -9223372036854775807L) {
                z2 = false;
            }
            i4h.p("Could not generate silent audio because duration is unknown.", z2);
        } else {
            i4h.q(vt7.i(cx4Var.t));
            b50 b50Var = new b50(cx4Var);
            if (b50Var.c == -1 || b50Var.a == -1 || b50Var.b == -1) {
                z2 = false;
            }
            i4h.p(b50Var, z2);
        }
        this.d.add(new u20(l14Var, j, cx4Var, z));
    }

    @Override
    public final int d() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final int e(Bitmap bitmap, by2 by2Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void f() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean g() {
        i4h.q(!this.m);
        i4h.q(this.d.isEmpty());
        te3 te3Var = (te3) this.b.remove();
        this.c.add(te3Var);
        this.e.compareAndSet(-9223372036854775807L, te3Var.e);
        LinkedHashMap linkedHashMap = je3.a;
        synchronized (je3.class) {
        }
        return true;
    }

    @Override
    public final boolean h(long j) {
        throw new UnsupportedOperationException();
    }

    public final ByteBuffer j() {
        boolean n;
        ByteBuffer d;
        mt7 mt7Var;
        boolean z;
        b50 b50Var;
        boolean z2;
        i4h.q(!this.m);
        if (!this.i) {
            d = f50.a;
        } else {
            if (this.g.f()) {
                a50 a50Var = this.g;
                while (true) {
                    ByteBuffer l = l();
                    if (!l.hasRemaining()) {
                        if (n()) {
                            a50Var.h();
                        }
                    } else {
                        a50Var.i(l);
                        if (l.hasRemaining()) {
                            break;
                        }
                    }
                }
            }
            if (!this.h.f()) {
                d = k();
            } else {
                a50 a50Var2 = this.h;
                while (true) {
                    ByteBuffer k = k();
                    if (!k.hasRemaining()) {
                        if (this.g.f()) {
                            n = this.g.e();
                        } else {
                            n = n();
                        }
                        if (n) {
                            a50Var2.h();
                        }
                    } else {
                        a50Var2.i(k);
                        if (k.hasRemaining()) {
                            break;
                        }
                    }
                }
                d = this.h.d();
            }
        }
        if (d.hasRemaining()) {
            d.remaining();
            LinkedHashMap linkedHashMap = je3.a;
            synchronized (je3.class) {
            }
            return d;
        }
        if (!m() && !this.d.isEmpty()) {
            s3b s3bVar = this.f;
            b50 b50Var2 = this.a;
            u20 u20Var = (u20) this.d.poll();
            u20Var.getClass();
            long j = u20Var.b;
            l14 l14Var = u20Var.a;
            this.l = u20Var.d;
            cx4 cx4Var = u20Var.c;
            if (cx4Var != null) {
                this.k = j;
                b50Var = new b50(cx4Var);
                mt7Var = cx4Var.m;
                z = false;
            } else {
                if (l14Var.f.a.isEmpty()) {
                    this.k = l14Var.b(j);
                } else {
                    this.k = j;
                }
                this.e.compareAndSet(-9223372036854775807L, 0L);
                mt7Var = null;
                z = true;
                b50Var = b50Var2;
            }
            long j2 = this.k;
            s3bVar.getClass();
            if (j2 < 0 && j2 != -9223372036854775807L) {
                z2 = false;
            } else {
                z2 = true;
            }
            i4h.f(z2);
            s3bVar.c = j2;
            if (this.i) {
                a50 a50Var3 = new a50(l14Var.h);
                this.g = a50Var3;
                this.h = i(l14Var, mt7Var, a50Var3.a(b50Var), b50Var2, s3bVar);
            }
            c50 c50Var = new c50((byte) 0);
            c50Var.a = 0L;
            d50 a = c50Var.a();
            this.g.b(a);
            this.h.b(a);
            this.j = false;
            this.i = true;
            if (z) {
                this.g.j();
                this.h.h();
            }
        }
        p();
        return f50.a;
    }

    public final ByteBuffer k() {
        if (this.g.f()) {
            return this.g.d();
        }
        return l();
    }

    public final ByteBuffer l() {
        while (true) {
            ConcurrentLinkedQueue concurrentLinkedQueue = this.c;
            te3 te3Var = (te3) concurrentLinkedQueue.peek();
            if (te3Var != null) {
                boolean isEndOfStream = te3Var.isEndOfStream();
                this.j = isEndOfStream;
                ConcurrentLinkedQueue concurrentLinkedQueue2 = this.b;
                if (isEndOfStream) {
                    te3 te3Var2 = (te3) concurrentLinkedQueue.remove();
                    te3Var2.clear();
                    te3Var2.e = 0L;
                    concurrentLinkedQueue2.add(te3Var2);
                    return f50.a;
                }
                ByteBuffer byteBuffer = te3Var.c;
                byteBuffer.getClass();
                if (byteBuffer.hasRemaining()) {
                    return byteBuffer;
                }
                te3 te3Var3 = (te3) concurrentLinkedQueue.remove();
                te3Var3.clear();
                te3Var3.e = 0L;
                concurrentLinkedQueue2.add(te3Var3);
            } else {
                return f50.a;
            }
        }
    }

    public final boolean m() {
        if (this.i) {
            if (this.c.isEmpty()) {
                if (!this.h.f() || this.h.e()) {
                    if (this.g.f() && !this.g.e()) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public final boolean n() {
        if (!this.j && this.d.isEmpty()) {
            return false;
        }
        return true;
    }

    public final boolean o() {
        if (this.m) {
            return true;
        }
        if (m() || !this.d.isEmpty()) {
            return false;
        }
        if (this.k != -9223372036854775807L) {
            return this.l;
        }
        return this.j;
    }

    public final void p() {
        if (!this.n && o()) {
            LinkedHashMap linkedHashMap = je3.a;
            synchronized (je3.class) {
            }
            this.n = true;
        }
    }
}
