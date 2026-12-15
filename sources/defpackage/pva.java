package defpackage;

import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
public abstract class pva implements ic3 {
    public final qh4 a;
    public final nc3[] e;
    public final pc3[] f;
    public int g;
    public int h;
    public nc3 i;
    public lc3 j;
    public boolean k;
    public boolean l;
    public int m;
    public Executor o;
    public ova p;
    public ova q;
    public final Object b = new Object();
    public long n = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public pva(nc3[] nc3VarArr, pc3[] pc3VarArr) {
        this.e = nc3VarArr;
        this.g = nc3VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = f();
        }
        this.f = pc3VarArr;
        this.h = pc3VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = g();
        }
        qh4 qh4Var = new qh4(this);
        this.a = qh4Var;
        qh4Var.start();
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
            k7f.p(z);
            this.n = j;
        }
    }

    @Override
    public final Object d() {
        boolean z;
        nc3 nc3Var;
        synchronized (this.b) {
            lc3 lc3Var = this.j;
            if (lc3Var == null) {
                if (this.i == null) {
                    z = true;
                } else {
                    z = false;
                }
                k7f.p(z);
                int i = this.g;
                if (i == 0) {
                    nc3Var = null;
                } else {
                    nc3[] nc3VarArr = this.e;
                    int i2 = i - 1;
                    this.g = i2;
                    nc3Var = nc3VarArr[i2];
                }
                this.i = nc3Var;
            } else {
                throw lc3Var;
            }
        }
        return nc3Var;
    }

    public nc3 f() {
        return new nc3(1, 0);
    }

    @Override
    public final void flush() {
        synchronized (this.b) {
            this.k = true;
            this.m = 0;
            nc3 nc3Var = this.i;
            if (nc3Var != null) {
                n(nc3Var, false);
                this.i = null;
            }
            while (!this.c.isEmpty()) {
                n((nc3) this.c.removeFirst(), false);
            }
            while (!this.d.isEmpty()) {
                ((pc3) this.d.removeFirst()).release();
            }
        }
    }

    public pc3 g() {
        return new SimpleDecoderOutputBuffer(new gx3(this, (byte) 17));
    }

    public lc3 h(Throwable th) {
        return new Exception("Unexpected decode error", th);
    }

    public abstract lc3 i(nc3 nc3Var, pc3 pc3Var, boolean z);

    public final boolean j() {
        lc3 h;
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
            nc3 nc3Var = (nc3) this.c.removeFirst();
            pc3[] pc3VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            pc3 pc3Var = pc3VarArr[i];
            boolean z2 = this.k;
            this.k = false;
            if (nc3Var.isEndOfStream()) {
                pc3Var.addFlag(4);
            } else {
                pc3Var.timeUs = nc3Var.e;
                if (nc3Var.isFirstSample()) {
                    pc3Var.addFlag(134217728);
                }
                if (!l(nc3Var.e)) {
                    pc3Var.shouldBeSkipped = true;
                }
                try {
                    h = i(nc3Var, pc3Var, z2);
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
                    pc3Var.release();
                } else {
                    boolean z3 = pc3Var.shouldBeSkipped;
                    int i2 = this.m;
                    if (z3) {
                        this.m = i2 + 1;
                        pc3Var.release();
                    } else {
                        pc3Var.skippedOutputBufferCount = i2;
                        this.m = 0;
                        this.d.addLast(pc3Var);
                        ova ovaVar = this.p;
                        Executor executor = this.o;
                        if (ovaVar != null && executor != null) {
                            executor.execute(ovaVar);
                        }
                    }
                }
                n(nc3Var, true);
            }
            return true;
        }
    }

    @Override
    public final pc3 c() {
        synchronized (this.b) {
            lc3 lc3Var = this.j;
            if (lc3Var == null) {
                if (this.d.isEmpty()) {
                    return null;
                }
                return (pc3) this.d.removeFirst();
            }
            throw lc3Var;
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
    public final void e(nc3 nc3Var) {
        boolean z;
        synchronized (this.b) {
            lc3 lc3Var = this.j;
            if (lc3Var == null) {
                if (nc3Var == this.i) {
                    z = true;
                } else {
                    z = false;
                }
                k7f.f(z);
                this.c.addLast(nc3Var);
                if (!this.c.isEmpty() && this.h > 0) {
                    this.b.notify();
                }
                this.i = null;
            } else {
                throw lc3Var;
            }
        }
    }

    public final void n(nc3 nc3Var, boolean z) {
        nc3Var.clear();
        int i = this.g;
        this.g = i + 1;
        this.e[i] = nc3Var;
        ova ovaVar = this.q;
        Executor executor = this.o;
        if (z && ovaVar != null && executor != null) {
            executor.execute(ovaVar);
        }
    }

    public final void o(pc3 pc3Var) {
        synchronized (this.b) {
            pc3Var.clear();
            pc3[] pc3VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            pc3VarArr[i] = pc3Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }

    public final void p(final hc3 hc3Var, Executor executor) {
        synchronized (this.b) {
            this.o = executor;
            this.p = new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    hc3 hc3Var2 = hc3Var;
                    switch (b) {
                        case 0:
                            hc3Var2.a();
                            return;
                        default:
                            hc3Var2.c();
                            return;
                    }
                }
            };
            this.q = new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    hc3 hc3Var2 = hc3Var;
                    switch (b) {
                        case 0:
                            hc3Var2.a();
                            return;
                        default:
                            hc3Var2.c();
                            return;
                    }
                }
            };
        }
    }

    public final void q(int i) {
        boolean z;
        int i2 = this.g;
        nc3[] nc3VarArr = this.e;
        if (i2 == nc3VarArr.length) {
            z = true;
        } else {
            z = false;
        }
        k7f.p(z);
        for (nc3 nc3Var : nc3VarArr) {
            nc3Var.c(i);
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
