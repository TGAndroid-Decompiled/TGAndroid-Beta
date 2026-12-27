package defpackage;

import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
public abstract class c5b implements oe3 {
    public final dm4 a;
    public final te3[] e;
    public final ve3[] f;
    public int g;
    public int h;
    public te3 i;
    public re3 j;
    public boolean k;
    public boolean l;
    public int m;
    public Executor o;
    public b5b p;
    public b5b q;
    public final Object b = new Object();
    public long n = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public c5b(te3[] te3VarArr, ve3[] ve3VarArr) {
        this.e = te3VarArr;
        this.g = te3VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = f();
        }
        this.f = ve3VarArr;
        this.h = ve3VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = g();
        }
        dm4 dm4Var = new dm4(this);
        this.a = dm4Var;
        dm4Var.start();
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
            i4h.q(z);
            this.n = j;
        }
    }

    @Override
    public final Object d() {
        boolean z;
        te3 te3Var;
        synchronized (this.b) {
            re3 re3Var = this.j;
            if (re3Var == null) {
                if (this.i == null) {
                    z = true;
                } else {
                    z = false;
                }
                i4h.q(z);
                int i = this.g;
                if (i == 0) {
                    te3Var = null;
                } else {
                    te3[] te3VarArr = this.e;
                    int i2 = i - 1;
                    this.g = i2;
                    te3Var = te3VarArr[i2];
                }
                this.i = te3Var;
            } else {
                throw re3Var;
            }
        }
        return te3Var;
    }

    public te3 f() {
        return new te3(1, 0);
    }

    @Override
    public final void flush() {
        synchronized (this.b) {
            this.k = true;
            this.m = 0;
            te3 te3Var = this.i;
            if (te3Var != null) {
                n(te3Var, false);
                this.i = null;
            }
            while (!this.c.isEmpty()) {
                n((te3) this.c.removeFirst(), false);
            }
            while (!this.d.isEmpty()) {
                ((ve3) this.d.removeFirst()).release();
            }
        }
    }

    public ve3 g() {
        return new SimpleDecoderOutputBuffer(new ux3(this, (byte) 20));
    }

    public re3 h(Throwable th) {
        return new Exception("Unexpected decode error", th);
    }

    public abstract re3 i(te3 te3Var, ve3 ve3Var, boolean z);

    public final boolean j() {
        re3 h;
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
            te3 te3Var = (te3) this.c.removeFirst();
            ve3[] ve3VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            ve3 ve3Var = ve3VarArr[i];
            boolean z2 = this.k;
            this.k = false;
            if (te3Var.isEndOfStream()) {
                ve3Var.addFlag(4);
            } else {
                ve3Var.timeUs = te3Var.e;
                if (te3Var.isFirstSample()) {
                    ve3Var.addFlag(134217728);
                }
                if (!l(te3Var.e)) {
                    ve3Var.shouldBeSkipped = true;
                }
                try {
                    h = i(te3Var, ve3Var, z2);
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
                    ve3Var.release();
                } else {
                    boolean z3 = ve3Var.shouldBeSkipped;
                    int i2 = this.m;
                    if (z3) {
                        this.m = i2 + 1;
                        ve3Var.release();
                    } else {
                        ve3Var.skippedOutputBufferCount = i2;
                        this.m = 0;
                        this.d.addLast(ve3Var);
                        b5b b5bVar = this.p;
                        Executor executor = this.o;
                        if (b5bVar != null && executor != null) {
                            executor.execute(b5bVar);
                        }
                    }
                }
                n(te3Var, true);
            }
            return true;
        }
    }

    @Override
    public final ve3 c() {
        synchronized (this.b) {
            re3 re3Var = this.j;
            if (re3Var == null) {
                if (this.d.isEmpty()) {
                    return null;
                }
                return (ve3) this.d.removeFirst();
            }
            throw re3Var;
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
    public final void e(te3 te3Var) {
        boolean z;
        synchronized (this.b) {
            re3 re3Var = this.j;
            if (re3Var == null) {
                if (te3Var == this.i) {
                    z = true;
                } else {
                    z = false;
                }
                i4h.f(z);
                this.c.addLast(te3Var);
                if (!this.c.isEmpty() && this.h > 0) {
                    this.b.notify();
                }
                this.i = null;
            } else {
                throw re3Var;
            }
        }
    }

    public final void n(te3 te3Var, boolean z) {
        te3Var.clear();
        int i = this.g;
        this.g = i + 1;
        this.e[i] = te3Var;
        b5b b5bVar = this.q;
        Executor executor = this.o;
        if (z && b5bVar != null && executor != null) {
            executor.execute(b5bVar);
        }
    }

    public final void o(ve3 ve3Var) {
        synchronized (this.b) {
            ve3Var.clear();
            ve3[] ve3VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            ve3VarArr[i] = ve3Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }

    public final void p(final ne3 ne3Var, Executor executor) {
        synchronized (this.b) {
            this.o = executor;
            this.p = new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    ne3 ne3Var2 = ne3Var;
                    switch (b) {
                        case 0:
                            ne3Var2.b();
                            return;
                        default:
                            ne3Var2.c();
                            return;
                    }
                }
            };
            this.q = new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    ne3 ne3Var2 = ne3Var;
                    switch (b) {
                        case 0:
                            ne3Var2.b();
                            return;
                        default:
                            ne3Var2.c();
                            return;
                    }
                }
            };
        }
    }

    public final void q(int i) {
        boolean z;
        int i2 = this.g;
        te3[] te3VarArr = this.e;
        if (i2 == te3VarArr.length) {
            z = true;
        } else {
            z = false;
        }
        i4h.q(z);
        for (te3 te3Var : te3VarArr) {
            te3Var.b(i);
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
