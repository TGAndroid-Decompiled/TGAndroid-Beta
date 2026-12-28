package defpackage;

import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
public final class g20 implements hd5 {
    public final m40 a;
    public final ConcurrentLinkedQueue b;
    public final ConcurrentLinkedQueue c;
    public final ConcurrentLinkedQueue d;
    public final AtomicLong e;
    public final usa f;
    public l40 g;
    public l40 h;
    public boolean i;
    public boolean j;
    public long k;
    public boolean l;
    public boolean m;
    public boolean n;

    public g20(m40 m40Var, jy3 jy3Var, dt4 dt4Var) {
        boolean z;
        m40 m40Var2 = new m40(dt4Var);
        if (m40Var2.c == -1 || m40Var2.a == -1 || m40Var2.b == -1) {
            z = false;
        } else {
            z = true;
        }
        evh.e(m40Var2, z);
        this.b = new ConcurrentLinkedQueue();
        ByteBuffer order = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
        for (int i = 0; i < 10; i++) {
            wb3 wb3Var = new wb3(2, 0);
            wb3Var.c = order;
            this.b.add(wb3Var);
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
        l40 l40Var = new l40(jy3Var.h);
        this.g = l40Var;
        m40 a = l40Var.a(m40Var2);
        l40 l40Var2 = this.g;
        o40 o40Var = o40.d;
        l40Var2.b(o40Var);
        l40 i2 = i(jy3Var, dt4Var.m, a, m40Var, obj);
        this.h = i2;
        i2.b(o40Var);
        m40 m40Var4 = this.h.d;
        this.a = m40Var4;
        evh.e(m40Var4, m40Var4.c == 2);
        this.e = new AtomicLong(-9223372036854775807L);
        this.k = -9223372036854775807L;
    }

    public static l40 i(jy3 jy3Var, jm7 jm7Var, m40 m40Var, m40 m40Var2, usa usaVar) {
        int i;
        ?? wu5Var = new wu5(4);
        wu5Var.c(usaVar);
        jy3Var.getClass();
        wu5Var.d(jy3Var.f.a);
        int i2 = m40Var2.a;
        int i3 = m40Var2.b;
        if (i2 != -1) {
            boolean z = false;
            iwa iwaVar = new iwa(false);
            if (i2 == -1 || i2 > 0) {
                z = true;
            }
            evh.f(z);
            iwaVar.c = i2;
            wu5Var.c(iwaVar);
        }
        if (i3 == 1 || i3 == 2) {
            ak1 ak1Var = new ak1();
            SparseArray sparseArray = (SparseArray) ak1Var.j;
            bk1 a = bk1.a(1, i3);
            sparseArray.put(a.a, a);
            bk1 a2 = bk1.a(2, i3);
            sparseArray.put(a2.a, a2);
            wu5Var.c(ak1Var);
        }
        l40 l40Var = new l40(wu5Var.g());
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
    public final wb3 b() {
        evh.q(!this.m);
        if (!this.d.isEmpty()) {
            return null;
        }
        return (wb3) this.b.peek();
    }

    @Override
    public final void c(jy3 jy3Var, long j, dt4 dt4Var, boolean z) {
        boolean z2 = true;
        evh.q(!this.m);
        if (dt4Var == null) {
            if (j == -9223372036854775807L) {
                z2 = false;
            }
            evh.p("Could not generate silent audio because duration is unknown.", z2);
        } else {
            evh.q(sm7.i(dt4Var.t));
            m40 m40Var = new m40(dt4Var);
            if (m40Var.c == -1 || m40Var.a == -1 || m40Var.b == -1) {
                z2 = false;
            }
            evh.p(m40Var, z2);
        }
        this.d.add(new f20(jy3Var, j, dt4Var, z));
    }

    @Override
    public final int d() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final int e(Bitmap bitmap, jv2 jv2Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void f() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean g() {
        evh.q(!this.m);
        evh.q(this.d.isEmpty());
        wb3 wb3Var = (wb3) this.b.remove();
        this.c.add(wb3Var);
        this.e.compareAndSet(-9223372036854775807L, wb3Var.e);
        LinkedHashMap linkedHashMap = mb3.a;
        synchronized (mb3.class) {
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
        jm7 jm7Var;
        boolean z;
        m40 m40Var;
        boolean z2;
        evh.q(!this.m);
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
            LinkedHashMap linkedHashMap = mb3.a;
            synchronized (mb3.class) {
            }
            return d;
        }
        if (!m() && !this.d.isEmpty()) {
            usa usaVar = this.f;
            m40 m40Var2 = this.a;
            f20 f20Var = (f20) this.d.poll();
            f20Var.getClass();
            long j = f20Var.b;
            jy3 jy3Var = f20Var.a;
            this.l = f20Var.d;
            dt4 dt4Var = f20Var.c;
            if (dt4Var != null) {
                this.k = j;
                m40Var = new m40(dt4Var);
                jm7Var = dt4Var.m;
                z = false;
            } else {
                if (jy3Var.f.a.isEmpty()) {
                    this.k = jy3Var.b(j);
                } else {
                    this.k = j;
                }
                this.e.compareAndSet(-9223372036854775807L, 0L);
                jm7Var = null;
                z = true;
                m40Var = m40Var2;
            }
            long j2 = this.k;
            usaVar.getClass();
            if (j2 < 0 && j2 != -9223372036854775807L) {
                z2 = false;
            } else {
                z2 = true;
            }
            evh.f(z2);
            usaVar.c = j2;
            if (this.i) {
                l40 l40Var3 = new l40(jy3Var.h);
                this.g = l40Var3;
                this.h = i(jy3Var, jm7Var, l40Var3.a(m40Var), m40Var2, usaVar);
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
            wb3 wb3Var = (wb3) concurrentLinkedQueue.peek();
            if (wb3Var != null) {
                boolean isEndOfStream = wb3Var.isEndOfStream();
                this.j = isEndOfStream;
                ConcurrentLinkedQueue concurrentLinkedQueue2 = this.b;
                if (isEndOfStream) {
                    wb3 wb3Var2 = (wb3) concurrentLinkedQueue.remove();
                    wb3Var2.clear();
                    wb3Var2.e = 0L;
                    concurrentLinkedQueue2.add(wb3Var2);
                    return q40.a;
                }
                ByteBuffer byteBuffer = wb3Var.c;
                byteBuffer.getClass();
                if (byteBuffer.hasRemaining()) {
                    return byteBuffer;
                }
                wb3 wb3Var3 = (wb3) concurrentLinkedQueue.remove();
                wb3Var3.clear();
                wb3Var3.e = 0L;
                concurrentLinkedQueue2.add(wb3Var3);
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
            LinkedHashMap linkedHashMap = mb3.a;
            synchronized (mb3.class) {
            }
            this.n = true;
        }
    }
}
