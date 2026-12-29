package defpackage;

import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
public final class g20 implements jd5 {
    public final m40 a;
    public final ConcurrentLinkedQueue b;
    public final ConcurrentLinkedQueue c;
    public final ConcurrentLinkedQueue d;
    public final AtomicLong e;
    public final nua f;
    public l40 g;
    public l40 h;
    public boolean i;
    public boolean j;
    public long k;
    public boolean l;
    public boolean m;
    public boolean n;

    public g20(m40 m40Var, ky3 ky3Var, et4 et4Var) {
        boolean z;
        m40 m40Var2 = new m40(et4Var);
        if (m40Var2.c == -1 || m40Var2.a == -1 || m40Var2.b == -1) {
            z = false;
        } else {
            z = true;
        }
        wyh.e(m40Var2, z);
        this.b = new ConcurrentLinkedQueue();
        ByteBuffer order = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
        for (int i = 0; i < 10; i++) {
            xb3 xb3Var = new xb3(2, 0);
            xb3Var.c = order;
            this.b.add(xb3Var);
        }
        this.c = new ConcurrentLinkedQueue();
        this.d = new ConcurrentLinkedQueue();
        ?? obj = new Object();
        m40 m40Var3 = m40.e;
        obj.d = m40Var3;
        obj.e = m40Var3;
        obj.b = -9223372036854775807L;
        obj.c = -9223372036854775807L;
        ByteBuffer byteBuffer = q40.a;
        obj.f = byteBuffer;
        obj.g = byteBuffer;
        obj.h = byteBuffer;
        this.f = obj;
        l40 l40Var = new l40(ky3Var.h);
        this.g = l40Var;
        m40 a = l40Var.a(m40Var2);
        l40 l40Var2 = this.g;
        o40 o40Var = o40.d;
        l40Var2.b(o40Var);
        l40 i2 = i(ky3Var, et4Var.m, a, m40Var, obj);
        this.h = i2;
        i2.b(o40Var);
        m40 m40Var4 = this.h.d;
        this.a = m40Var4;
        wyh.e(m40Var4, m40Var4.c == 2);
        this.e = new AtomicLong(-9223372036854775807L);
        this.k = -9223372036854775807L;
    }

    public static l40 i(ky3 ky3Var, on7 on7Var, m40 m40Var, m40 m40Var2, nua nuaVar) {
        int i;
        ?? yu5Var = new yu5(4);
        yu5Var.c(nuaVar);
        ky3Var.getClass();
        yu5Var.d(ky3Var.f.a);
        int i2 = m40Var2.a;
        int i3 = m40Var2.b;
        if (i2 != -1) {
            boolean z = false;
            dya dyaVar = new dya(false);
            if (i2 == -1 || i2 > 0) {
                z = true;
            }
            wyh.f(z);
            dyaVar.c = i2;
            yu5Var.c(dyaVar);
        }
        if (i3 == 1 || i3 == 2) {
            bk1 bk1Var = new bk1();
            SparseArray sparseArray = (SparseArray) bk1Var.j;
            ck1 a = ck1.a(1, i3);
            sparseArray.put(a.a, a);
            ck1 a2 = ck1.a(2, i3);
            sparseArray.put(a2.a, a2);
            yu5Var.c(bk1Var);
        }
        l40 l40Var = new l40(yu5Var.g());
        m40 a3 = l40Var.a(m40Var);
        if ((i2 != -1 && i2 != a3.a) || ((i3 != -1 && i3 != a3.b) || ((i = m40Var2.c) != -1 && i != a3.c))) {
            throw new p40("Audio can not be modified to match downstream format", m40Var);
        }
        return l40Var;
    }

    @Override
    public final Surface a() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final xb3 b() {
        wyh.q(!this.m);
        if (!this.d.isEmpty()) {
            return null;
        }
        return (xb3) this.b.peek();
    }

    @Override
    public final void c(ky3 ky3Var, long j, et4 et4Var, boolean z) {
        boolean z2 = true;
        wyh.q(!this.m);
        if (et4Var == null) {
            if (j == -9223372036854775807L) {
                z2 = false;
            }
            wyh.p("Could not generate silent audio because duration is unknown.", z2);
        } else {
            wyh.q(xn7.i(et4Var.t));
            m40 m40Var = new m40(et4Var);
            if (m40Var.c == -1 || m40Var.a == -1 || m40Var.b == -1) {
                z2 = false;
            }
            wyh.p(m40Var, z2);
        }
        this.d.add(new f20(ky3Var, j, et4Var, z));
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
        wyh.q(!this.m);
        wyh.q(this.d.isEmpty());
        xb3 xb3Var = (xb3) this.b.remove();
        this.c.add(xb3Var);
        this.e.compareAndSet(-9223372036854775807L, xb3Var.e);
        LinkedHashMap linkedHashMap = nb3.a;
        synchronized (nb3.class) {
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
        on7 on7Var;
        boolean z;
        m40 m40Var;
        boolean z2;
        wyh.q(!this.m);
        if (!this.i) {
            d = q40.a;
        } else {
            if (this.g.f()) {
                l40 l40Var = this.g;
                while (true) {
                    ByteBuffer l = l();
                    if (!l.hasRemaining()) {
                        if (n()) {
                            l40Var.h();
                        }
                    } else {
                        l40Var.i(l);
                        if (l.hasRemaining()) {
                            break;
                        }
                    }
                }
            }
            if (!this.h.f()) {
                d = k();
            } else {
                l40 l40Var2 = this.h;
                while (true) {
                    ByteBuffer k = k();
                    if (!k.hasRemaining()) {
                        if (this.g.f()) {
                            n = this.g.e();
                        } else {
                            n = n();
                        }
                        if (n) {
                            l40Var2.h();
                        }
                    } else {
                        l40Var2.i(k);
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
            LinkedHashMap linkedHashMap = nb3.a;
            synchronized (nb3.class) {
            }
            return d;
        }
        if (!m() && !this.d.isEmpty()) {
            nua nuaVar = this.f;
            m40 m40Var2 = this.a;
            f20 f20Var = (f20) this.d.poll();
            f20Var.getClass();
            long j = f20Var.b;
            ky3 ky3Var = f20Var.a;
            this.l = f20Var.d;
            et4 et4Var = f20Var.c;
            if (et4Var != null) {
                this.k = j;
                m40Var = new m40(et4Var);
                on7Var = et4Var.m;
                z = false;
            } else {
                if (ky3Var.f.a.isEmpty()) {
                    this.k = ky3Var.b(j);
                } else {
                    this.k = j;
                }
                this.e.compareAndSet(-9223372036854775807L, 0L);
                on7Var = null;
                z = true;
                m40Var = m40Var2;
            }
            long j2 = this.k;
            nuaVar.getClass();
            if (j2 < 0 && j2 != -9223372036854775807L) {
                z2 = false;
            } else {
                z2 = true;
            }
            wyh.f(z2);
            nuaVar.c = j2;
            if (this.i) {
                l40 l40Var3 = new l40(ky3Var.h);
                this.g = l40Var3;
                this.h = i(ky3Var, on7Var, l40Var3.a(m40Var), m40Var2, nuaVar);
            }
            n40 n40Var = new n40((byte) 0);
            n40Var.a = 0L;
            o40 a = n40Var.a();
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
        return q40.a;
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
            xb3 xb3Var = (xb3) concurrentLinkedQueue.peek();
            if (xb3Var != null) {
                boolean isEndOfStream = xb3Var.isEndOfStream();
                this.j = isEndOfStream;
                ConcurrentLinkedQueue concurrentLinkedQueue2 = this.b;
                if (isEndOfStream) {
                    xb3 xb3Var2 = (xb3) concurrentLinkedQueue.remove();
                    xb3Var2.clear();
                    xb3Var2.e = 0L;
                    concurrentLinkedQueue2.add(xb3Var2);
                    return q40.a;
                }
                ByteBuffer byteBuffer = xb3Var.c;
                byteBuffer.getClass();
                if (byteBuffer.hasRemaining()) {
                    return byteBuffer;
                }
                xb3 xb3Var3 = (xb3) concurrentLinkedQueue.remove();
                xb3Var3.clear();
                xb3Var3.e = 0L;
                concurrentLinkedQueue2.add(xb3Var3);
            } else {
                return q40.a;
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
            LinkedHashMap linkedHashMap = nb3.a;
            synchronized (nb3.class) {
            }
            this.n = true;
        }
    }
}
