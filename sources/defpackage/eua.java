package defpackage;

import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
public abstract class eua implements ub3 {
    public final bh4 a;
    public final zb3[] e;
    public final bc3[] f;
    public int g;
    public int h;
    public zb3 i;
    public xb3 j;
    public boolean k;
    public boolean l;
    public int m;
    public Executor o;
    public dua p;
    public dua q;
    public final Object b = new Object();
    public long n = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public eua(zb3[] zb3VarArr, bc3[] bc3VarArr) {
        this.e = zb3VarArr;
        this.g = zb3VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = f();
        }
        this.f = bc3VarArr;
        this.h = bc3VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = g();
        }
        bh4 bh4Var = new bh4(this);
        this.a = bh4Var;
        bh4Var.start();
    }

    @Override
    public final void a(long j) {
        boolean z;
        synchronized (this.b) {
            if (this.g != this.e.length && !this.k) {
                z = false;
            } else {
                z = true;
            }
            g5f.p(z);
            this.n = j;
        }
    }

    @Override
    public final Object d() {
        boolean z;
        zb3 zb3Var;
        synchronized (this.b) {
            xb3 xb3Var = this.j;
            if (xb3Var == null) {
                if (this.i == null) {
                    z = true;
                } else {
                    z = false;
                }
                g5f.p(z);
                int i = this.g;
                if (i == 0) {
                    zb3Var = null;
                } else {
                    zb3[] zb3VarArr = this.e;
                    int i2 = i - 1;
                    this.g = i2;
                    zb3Var = zb3VarArr[i2];
                }
                this.i = zb3Var;
            } else {
                throw xb3Var;
            }
        }
        return zb3Var;
    }

    public zb3 f() {
        return new zb3(1, 0);
    }

    @Override
    public final void flush() {
        synchronized (this.b) {
            this.k = true;
            this.m = 0;
            zb3 zb3Var = this.i;
            if (zb3Var != null) {
                n(zb3Var, false);
                this.i = null;
            }
            while (!this.c.isEmpty()) {
                n((zb3) this.c.removeFirst(), false);
            }
            while (!this.d.isEmpty()) {
                ((bc3) this.d.removeFirst()).release();
            }
        }
    }

    public bc3 g() {
        return new SimpleDecoderOutputBuffer(new lw3(this, (byte) 18));
    }

    public xb3 h(Throwable th) {
        return new Exception("Unexpected decode error", th);
    }

    public abstract xb3 i(zb3 zb3Var, bc3 bc3Var, boolean z);

    public final boolean j() {
        xb3 h;
        boolean z;
        synchronized (this.b) {
            while (!this.l) {
                if (!this.c.isEmpty() && this.h > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    break;
                }
                this.b.wait();
            }
            if (this.l) {
                return false;
            }
            zb3 zb3Var = (zb3) this.c.removeFirst();
            bc3[] bc3VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            bc3 bc3Var = bc3VarArr[i];
            boolean z2 = this.k;
            this.k = false;
            if (zb3Var.isEndOfStream()) {
                bc3Var.addFlag(4);
            } else {
                bc3Var.timeUs = zb3Var.e;
                if (zb3Var.isFirstSample()) {
                    bc3Var.addFlag(134217728);
                }
                if (!l(zb3Var.e)) {
                    bc3Var.shouldBeSkipped = true;
                }
                try {
                    h = i(zb3Var, bc3Var, z2);
                } catch (OutOfMemoryError e) {
                    h = h(e);
                } catch (RuntimeException e2) {
                    h = h(e2);
                }
                if (h != null) {
                    synchronized (this.b) {
                        this.j = h;
                    }
                    return false;
                }
            }
            synchronized (this.b) {
                if (this.k) {
                    bc3Var.release();
                } else {
                    boolean z3 = bc3Var.shouldBeSkipped;
                    int i2 = this.m;
                    if (z3) {
                        this.m = i2 + 1;
                        bc3Var.release();
                    } else {
                        bc3Var.skippedOutputBufferCount = i2;
                        this.m = 0;
                        this.d.addLast(bc3Var);
                        dua duaVar = this.p;
                        Executor executor = this.o;
                        if (duaVar != null && executor != null) {
                            executor.execute(duaVar);
                        }
                    }
                }
                n(zb3Var, true);
            }
            return true;
        }
    }

    @Override
    public final bc3 c() {
        synchronized (this.b) {
            xb3 xb3Var = this.j;
            if (xb3Var == null) {
                if (this.d.isEmpty()) {
                    return null;
                }
                return (bc3) this.d.removeFirst();
            }
            throw xb3Var;
        }
    }

    public final boolean l(long j) {
        boolean z;
        synchronized (this.b) {
            long j2 = this.n;
            if (j2 != -9223372036854775807L && j < j2) {
                z = false;
            } else {
                z = true;
            }
        }
        return z;
    }

    @Override
    public final void e(zb3 zb3Var) {
        boolean z;
        synchronized (this.b) {
            xb3 xb3Var = this.j;
            if (xb3Var == null) {
                if (zb3Var == this.i) {
                    z = true;
                } else {
                    z = false;
                }
                g5f.f(z);
                this.c.addLast(zb3Var);
                if (!this.c.isEmpty() && this.h > 0) {
                    this.b.notify();
                }
                this.i = null;
            } else {
                throw xb3Var;
            }
        }
    }

    public final void n(zb3 zb3Var, boolean z) {
        zb3Var.clear();
        int i = this.g;
        this.g = i + 1;
        this.e[i] = zb3Var;
        dua duaVar = this.q;
        Executor executor = this.o;
        if (z && duaVar != null && executor != null) {
            executor.execute(duaVar);
        }
    }

    public final void o(bc3 bc3Var) {
        synchronized (this.b) {
            bc3Var.clear();
            bc3[] bc3VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            bc3VarArr[i] = bc3Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }

    public final void p(final tb3 tb3Var, Executor executor) {
        synchronized (this.b) {
            this.o = executor;
            this.p = new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    tb3 tb3Var2 = tb3Var;
                    switch (b) {
                        case 0:
                            tb3Var2.a();
                            return;
                        default:
                            tb3Var2.b();
                            return;
                    }
                }
            };
            this.q = new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    tb3 tb3Var2 = tb3Var;
                    switch (b) {
                        case 0:
                            tb3Var2.a();
                            return;
                        default:
                            tb3Var2.b();
                            return;
                    }
                }
            };
        }
    }

    public final void q(int i) {
        boolean z;
        int i2 = this.g;
        zb3[] zb3VarArr = this.e;
        if (i2 == zb3VarArr.length) {
            z = true;
        } else {
            z = false;
        }
        g5f.p(z);
        for (zb3 zb3Var : zb3VarArr) {
            zb3Var.b(i);
        }
    }

    @Override
    public void release() {
        synchronized (this.b) {
            this.l = true;
            this.b.notify();
        }
        try {
            this.a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
