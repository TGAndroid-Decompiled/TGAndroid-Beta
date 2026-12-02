package defpackage;

import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
public abstract class ora implements mb3 {
    public final kg4 a;
    public final rb3[] e;
    public final tb3[] f;
    public int g;
    public int h;
    public rb3 i;
    public pb3 j;
    public boolean k;
    public boolean l;
    public int m;
    public Executor o;
    public nra p;
    public nra q;
    public final Object b = new Object();
    public long n = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public ora(rb3[] rb3VarArr, tb3[] tb3VarArr) {
        this.e = rb3VarArr;
        this.g = rb3VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = f();
        }
        this.f = tb3VarArr;
        this.h = tb3VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = g();
        }
        kg4 kg4Var = new kg4(this);
        this.a = kg4Var;
        kg4Var.start();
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
            w2f.p(z);
            this.n = j;
        }
    }

    @Override
    public final Object d() {
        boolean z;
        rb3 rb3Var;
        synchronized (this.b) {
            pb3 pb3Var = this.j;
            if (pb3Var == null) {
                if (this.i == null) {
                    z = true;
                } else {
                    z = false;
                }
                w2f.p(z);
                int i = this.g;
                if (i == 0) {
                    rb3Var = null;
                } else {
                    rb3[] rb3VarArr = this.e;
                    int i2 = i - 1;
                    this.g = i2;
                    rb3Var = rb3VarArr[i2];
                }
                this.i = rb3Var;
            } else {
                throw pb3Var;
            }
        }
        return rb3Var;
    }

    public rb3 f() {
        return new rb3(1, 0);
    }

    @Override
    public final void flush() {
        synchronized (this.b) {
            this.k = true;
            this.m = 0;
            rb3 rb3Var = this.i;
            if (rb3Var != null) {
                n(rb3Var, false);
                this.i = null;
            }
            while (!this.c.isEmpty()) {
                n((rb3) this.c.removeFirst(), false);
            }
            while (!this.d.isEmpty()) {
                ((tb3) this.d.removeFirst()).release();
            }
        }
    }

    public tb3 g() {
        return new SimpleDecoderOutputBuffer(new iw3(this, (byte) 17));
    }

    public pb3 h(Throwable th) {
        return new Exception("Unexpected decode error", th);
    }

    public abstract pb3 i(rb3 rb3Var, tb3 tb3Var, boolean z);

    public final boolean j() {
        pb3 h;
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
            rb3 rb3Var = (rb3) this.c.removeFirst();
            tb3[] tb3VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            tb3 tb3Var = tb3VarArr[i];
            boolean z2 = this.k;
            this.k = false;
            if (rb3Var.isEndOfStream()) {
                tb3Var.addFlag(4);
            } else {
                tb3Var.timeUs = rb3Var.e;
                if (rb3Var.isFirstSample()) {
                    tb3Var.addFlag(134217728);
                }
                if (!l(rb3Var.e)) {
                    tb3Var.shouldBeSkipped = true;
                }
                try {
                    h = i(rb3Var, tb3Var, z2);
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
                    tb3Var.release();
                } else {
                    boolean z3 = tb3Var.shouldBeSkipped;
                    int i2 = this.m;
                    if (z3) {
                        this.m = i2 + 1;
                        tb3Var.release();
                    } else {
                        tb3Var.skippedOutputBufferCount = i2;
                        this.m = 0;
                        this.d.addLast(tb3Var);
                        nra nraVar = this.p;
                        Executor executor = this.o;
                        if (nraVar != null && executor != null) {
                            executor.execute(nraVar);
                        }
                    }
                }
                n(rb3Var, true);
            }
            return true;
        }
    }

    @Override
    public final tb3 c() {
        synchronized (this.b) {
            pb3 pb3Var = this.j;
            if (pb3Var == null) {
                if (this.d.isEmpty()) {
                    return null;
                }
                return (tb3) this.d.removeFirst();
            }
            throw pb3Var;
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
    public final void e(rb3 rb3Var) {
        boolean z;
        synchronized (this.b) {
            pb3 pb3Var = this.j;
            if (pb3Var == null) {
                if (rb3Var == this.i) {
                    z = true;
                } else {
                    z = false;
                }
                w2f.f(z);
                this.c.addLast(rb3Var);
                if (!this.c.isEmpty() && this.h > 0) {
                    this.b.notify();
                }
                this.i = null;
            } else {
                throw pb3Var;
            }
        }
    }

    public final void n(rb3 rb3Var, boolean z) {
        rb3Var.clear();
        int i = this.g;
        this.g = i + 1;
        this.e[i] = rb3Var;
        nra nraVar = this.q;
        Executor executor = this.o;
        if (z && nraVar != null && executor != null) {
            executor.execute(nraVar);
        }
    }

    public final void o(tb3 tb3Var) {
        synchronized (this.b) {
            tb3Var.clear();
            tb3[] tb3VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            tb3VarArr[i] = tb3Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }

    public final void p(final lb3 lb3Var, Executor executor) {
        synchronized (this.b) {
            this.o = executor;
            this.p = new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    lb3 lb3Var2 = lb3Var;
                    switch (b) {
                        case 0:
                            lb3Var2.a();
                            return;
                        default:
                            lb3Var2.b();
                            return;
                    }
                }
            };
            this.q = new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    lb3 lb3Var2 = lb3Var;
                    switch (b) {
                        case 0:
                            lb3Var2.a();
                            return;
                        default:
                            lb3Var2.b();
                            return;
                    }
                }
            };
        }
    }

    public final void q(int i) {
        boolean z;
        int i2 = this.g;
        rb3[] rb3VarArr = this.e;
        if (i2 == rb3VarArr.length) {
            z = true;
        } else {
            z = false;
        }
        w2f.p(z);
        for (rb3 rb3Var : rb3VarArr) {
            rb3Var.c(i);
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
