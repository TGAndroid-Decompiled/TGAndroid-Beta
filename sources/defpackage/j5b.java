package defpackage;

import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
public abstract class j5b implements we3 {
    public final km4 a;
    public final bf3[] e;
    public final df3[] f;
    public int g;
    public int h;
    public bf3 i;
    public ze3 j;
    public boolean k;
    public boolean l;
    public int m;
    public Executor o;
    public i5b p;
    public i5b q;
    public final Object b = new Object();
    public long n = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public j5b(bf3[] bf3VarArr, df3[] df3VarArr) {
        this.e = bf3VarArr;
        this.g = bf3VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = f();
        }
        this.f = df3VarArr;
        this.h = df3VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = g();
        }
        km4 km4Var = new km4(this);
        this.a = km4Var;
        km4Var.start();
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
            alf.q(z);
            this.n = j;
        }
    }

    @Override
    public final Object d() {
        boolean z;
        bf3 bf3Var;
        synchronized (this.b) {
            ze3 ze3Var = this.j;
            if (ze3Var == null) {
                if (this.i == null) {
                    z = true;
                } else {
                    z = false;
                }
                alf.q(z);
                int i = this.g;
                if (i == 0) {
                    bf3Var = null;
                } else {
                    bf3[] bf3VarArr = this.e;
                    int i2 = i - 1;
                    this.g = i2;
                    bf3Var = bf3VarArr[i2];
                }
                this.i = bf3Var;
            } else {
                throw ze3Var;
            }
        }
        return bf3Var;
    }

    public bf3 f() {
        return new bf3(1, 0);
    }

    @Override
    public final void flush() {
        synchronized (this.b) {
            this.k = true;
            this.m = 0;
            bf3 bf3Var = this.i;
            if (bf3Var != null) {
                n(bf3Var, false);
                this.i = null;
            }
            while (!this.c.isEmpty()) {
                n((bf3) this.c.removeFirst(), false);
            }
            while (!this.d.isEmpty()) {
                ((df3) this.d.removeFirst()).release();
            }
        }
    }

    public df3 g() {
        return new SimpleDecoderOutputBuffer(new ay3(this, (byte) 20));
    }

    public ze3 h(Throwable th) {
        return new Exception("Unexpected decode error", th);
    }

    public abstract ze3 i(bf3 bf3Var, df3 df3Var, boolean z);

    public final boolean j() {
        ze3 h;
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
            bf3 bf3Var = (bf3) this.c.removeFirst();
            df3[] df3VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            df3 df3Var = df3VarArr[i];
            boolean z2 = this.k;
            this.k = false;
            if (bf3Var.isEndOfStream()) {
                df3Var.addFlag(4);
            } else {
                df3Var.timeUs = bf3Var.e;
                if (bf3Var.isFirstSample()) {
                    df3Var.addFlag(134217728);
                }
                if (!l(bf3Var.e)) {
                    df3Var.shouldBeSkipped = true;
                }
                try {
                    h = i(bf3Var, df3Var, z2);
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
                    df3Var.release();
                } else {
                    boolean z3 = df3Var.shouldBeSkipped;
                    int i2 = this.m;
                    if (z3) {
                        this.m = i2 + 1;
                        df3Var.release();
                    } else {
                        df3Var.skippedOutputBufferCount = i2;
                        this.m = 0;
                        this.d.addLast(df3Var);
                        i5b i5bVar = this.p;
                        Executor executor = this.o;
                        if (i5bVar != null && executor != null) {
                            executor.execute(i5bVar);
                        }
                    }
                }
                n(bf3Var, true);
            }
            return true;
        }
    }

    @Override
    public final df3 c() {
        synchronized (this.b) {
            ze3 ze3Var = this.j;
            if (ze3Var == null) {
                if (this.d.isEmpty()) {
                    return null;
                }
                return (df3) this.d.removeFirst();
            }
            throw ze3Var;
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
    public final void e(bf3 bf3Var) {
        boolean z;
        synchronized (this.b) {
            ze3 ze3Var = this.j;
            if (ze3Var == null) {
                if (bf3Var == this.i) {
                    z = true;
                } else {
                    z = false;
                }
                alf.f(z);
                this.c.addLast(bf3Var);
                if (!this.c.isEmpty() && this.h > 0) {
                    this.b.notify();
                }
                this.i = null;
            } else {
                throw ze3Var;
            }
        }
    }

    public final void n(bf3 bf3Var, boolean z) {
        bf3Var.clear();
        int i = this.g;
        this.g = i + 1;
        this.e[i] = bf3Var;
        i5b i5bVar = this.q;
        Executor executor = this.o;
        if (z && i5bVar != null && executor != null) {
            executor.execute(i5bVar);
        }
    }

    public final void o(df3 df3Var) {
        synchronized (this.b) {
            df3Var.clear();
            df3[] df3VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            df3VarArr[i] = df3Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }

    public final void p(final ve3 ve3Var, Executor executor) {
        synchronized (this.b) {
            this.o = executor;
            this.p = new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    ve3 ve3Var2 = ve3Var;
                    switch (b) {
                        case 0:
                            ve3Var2.a();
                            return;
                        default:
                            ve3Var2.c();
                            return;
                    }
                }
            };
            this.q = new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    ve3 ve3Var2 = ve3Var;
                    switch (b) {
                        case 0:
                            ve3Var2.a();
                            return;
                        default:
                            ve3Var2.c();
                            return;
                    }
                }
            };
        }
    }

    public final void q(int i) {
        boolean z;
        int i2 = this.g;
        bf3[] bf3VarArr = this.e;
        if (i2 == bf3VarArr.length) {
            z = true;
        } else {
            z = false;
        }
        alf.q(z);
        for (bf3 bf3Var : bf3VarArr) {
            bf3Var.b(i);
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
