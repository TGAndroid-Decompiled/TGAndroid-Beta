package defpackage;

import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
public abstract class rxa implements dc3 {
    public final oh4 a;
    public final ic3[] e;
    public final kc3[] f;
    public int g;
    public int h;
    public ic3 i;
    public gc3 j;
    public boolean k;
    public boolean l;
    public int m;
    public Executor o;
    public qxa p;
    public qxa q;
    public final Object b = new Object();
    public long n = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public rxa(ic3[] ic3VarArr, kc3[] kc3VarArr) {
        this.e = ic3VarArr;
        this.g = ic3VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = f();
        }
        this.f = kc3VarArr;
        this.h = kc3VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = g();
        }
        oh4 oh4Var = new oh4(this);
        this.a = oh4Var;
        oh4Var.start();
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
            vaf.p(z);
            this.n = j;
        }
    }

    @Override
    public final Object d() {
        boolean z;
        ic3 ic3Var;
        synchronized (this.b) {
            gc3 gc3Var = this.j;
            if (gc3Var == null) {
                if (this.i == null) {
                    z = true;
                } else {
                    z = false;
                }
                vaf.p(z);
                int i = this.g;
                if (i == 0) {
                    ic3Var = null;
                } else {
                    ic3[] ic3VarArr = this.e;
                    int i2 = i - 1;
                    this.g = i2;
                    ic3Var = ic3VarArr[i2];
                }
                this.i = ic3Var;
            } else {
                throw gc3Var;
            }
        }
        return ic3Var;
    }

    public ic3 f() {
        return new ic3(1, 0);
    }

    @Override
    public final void flush() {
        synchronized (this.b) {
            this.k = true;
            this.m = 0;
            ic3 ic3Var = this.i;
            if (ic3Var != null) {
                n(ic3Var, false);
                this.i = null;
            }
            while (!this.c.isEmpty()) {
                n((ic3) this.c.removeFirst(), false);
            }
            while (!this.d.isEmpty()) {
                ((kc3) this.d.removeFirst()).release();
            }
        }
    }

    public kc3 g() {
        return new SimpleDecoderOutputBuffer(new dx3(this, (byte) 18));
    }

    public gc3 h(Throwable th) {
        return new Exception("Unexpected decode error", th);
    }

    public abstract gc3 i(ic3 ic3Var, kc3 kc3Var, boolean z);

    public final boolean j() {
        gc3 h;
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
            ic3 ic3Var = (ic3) this.c.removeFirst();
            kc3[] kc3VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            kc3 kc3Var = kc3VarArr[i];
            boolean z2 = this.k;
            this.k = false;
            if (ic3Var.isEndOfStream()) {
                kc3Var.addFlag(4);
            } else {
                kc3Var.timeUs = ic3Var.e;
                if (ic3Var.isFirstSample()) {
                    kc3Var.addFlag(134217728);
                }
                if (!l(ic3Var.e)) {
                    kc3Var.shouldBeSkipped = true;
                }
                try {
                    h = i(ic3Var, kc3Var, z2);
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
                    kc3Var.release();
                } else {
                    boolean z3 = kc3Var.shouldBeSkipped;
                    int i2 = this.m;
                    if (z3) {
                        this.m = i2 + 1;
                        kc3Var.release();
                    } else {
                        kc3Var.skippedOutputBufferCount = i2;
                        this.m = 0;
                        this.d.addLast(kc3Var);
                        qxa qxaVar = this.p;
                        Executor executor = this.o;
                        if (qxaVar != null && executor != null) {
                            executor.execute(qxaVar);
                        }
                    }
                }
                n(ic3Var, true);
            }
            return true;
        }
    }

    @Override
    public final kc3 c() {
        synchronized (this.b) {
            gc3 gc3Var = this.j;
            if (gc3Var == null) {
                if (this.d.isEmpty()) {
                    return null;
                }
                return (kc3) this.d.removeFirst();
            }
            throw gc3Var;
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
    public final void e(ic3 ic3Var) {
        boolean z;
        synchronized (this.b) {
            gc3 gc3Var = this.j;
            if (gc3Var == null) {
                if (ic3Var == this.i) {
                    z = true;
                } else {
                    z = false;
                }
                vaf.f(z);
                this.c.addLast(ic3Var);
                if (!this.c.isEmpty() && this.h > 0) {
                    this.b.notify();
                }
                this.i = null;
            } else {
                throw gc3Var;
            }
        }
    }

    public final void n(ic3 ic3Var, boolean z) {
        ic3Var.clear();
        int i = this.g;
        this.g = i + 1;
        this.e[i] = ic3Var;
        qxa qxaVar = this.q;
        Executor executor = this.o;
        if (z && qxaVar != null && executor != null) {
            executor.execute(qxaVar);
        }
    }

    public final void o(kc3 kc3Var) {
        synchronized (this.b) {
            kc3Var.clear();
            kc3[] kc3VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            kc3VarArr[i] = kc3Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }

    public final void p(final cc3 cc3Var, Executor executor) {
        synchronized (this.b) {
            this.o = executor;
            this.p = new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    cc3 cc3Var2 = cc3Var;
                    switch (b) {
                        case 0:
                            cc3Var2.a();
                            return;
                        default:
                            cc3Var2.c();
                            return;
                    }
                }
            };
            this.q = new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    cc3 cc3Var2 = cc3Var;
                    switch (b) {
                        case 0:
                            cc3Var2.a();
                            return;
                        default:
                            cc3Var2.c();
                            return;
                    }
                }
            };
        }
    }

    public final void q(int i) {
        boolean z;
        int i2 = this.g;
        ic3[] ic3VarArr = this.e;
        if (i2 == ic3VarArr.length) {
            z = true;
        } else {
            z = false;
        }
        vaf.p(z);
        for (ic3 ic3Var : ic3VarArr) {
            ic3Var.c(i);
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
