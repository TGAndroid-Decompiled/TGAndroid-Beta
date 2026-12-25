package defpackage;

import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
public abstract class k4b implements ue3 {
    public final im4 a;
    public final ze3[] e;
    public final bf3[] f;
    public int g;
    public int h;
    public ze3 i;
    public xe3 j;
    public boolean k;
    public boolean l;
    public int m;
    public Executor o;
    public j4b p;
    public j4b q;
    public final Object b = new Object();
    public long n = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public k4b(ze3[] ze3VarArr, bf3[] bf3VarArr) {
        this.e = ze3VarArr;
        this.g = ze3VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = f();
        }
        this.f = bf3VarArr;
        this.h = bf3VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = g();
        }
        im4 im4Var = new im4(this);
        this.a = im4Var;
        im4Var.start();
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
            tjf.q(z);
            this.n = j;
        }
    }

    @Override
    public final Object d() {
        boolean z;
        ze3 ze3Var;
        synchronized (this.b) {
            xe3 xe3Var = this.j;
            if (xe3Var == null) {
                if (this.i == null) {
                    z = true;
                } else {
                    z = false;
                }
                tjf.q(z);
                int i = this.g;
                if (i == 0) {
                    ze3Var = null;
                } else {
                    ze3[] ze3VarArr = this.e;
                    int i2 = i - 1;
                    this.g = i2;
                    ze3Var = ze3VarArr[i2];
                }
                this.i = ze3Var;
            } else {
                throw xe3Var;
            }
        }
        return ze3Var;
    }

    public ze3 f() {
        return new ze3(1, 0);
    }

    @Override
    public final void flush() {
        synchronized (this.b) {
            this.k = true;
            this.m = 0;
            ze3 ze3Var = this.i;
            if (ze3Var != null) {
                n(ze3Var, false);
                this.i = null;
            }
            while (!this.c.isEmpty()) {
                n((ze3) this.c.removeFirst(), false);
            }
            while (!this.d.isEmpty()) {
                ((bf3) this.d.removeFirst()).release();
            }
        }
    }

    public bf3 g() {
        return new SimpleDecoderOutputBuffer(new yx3(this, (byte) 20));
    }

    public xe3 h(Throwable th) {
        return new Exception("Unexpected decode error", th);
    }

    public abstract xe3 i(ze3 ze3Var, bf3 bf3Var, boolean z);

    public final boolean j() {
        xe3 h;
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
            ze3 ze3Var = (ze3) this.c.removeFirst();
            bf3[] bf3VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            bf3 bf3Var = bf3VarArr[i];
            boolean z2 = this.k;
            this.k = false;
            if (ze3Var.isEndOfStream()) {
                bf3Var.addFlag(4);
            } else {
                bf3Var.timeUs = ze3Var.e;
                if (ze3Var.isFirstSample()) {
                    bf3Var.addFlag(134217728);
                }
                if (!l(ze3Var.e)) {
                    bf3Var.shouldBeSkipped = true;
                }
                try {
                    h = i(ze3Var, bf3Var, z2);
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
                    bf3Var.release();
                } else {
                    boolean z3 = bf3Var.shouldBeSkipped;
                    int i2 = this.m;
                    if (z3) {
                        this.m = i2 + 1;
                        bf3Var.release();
                    } else {
                        bf3Var.skippedOutputBufferCount = i2;
                        this.m = 0;
                        this.d.addLast(bf3Var);
                        j4b j4bVar = this.p;
                        Executor executor = this.o;
                        if (j4bVar != null && executor != null) {
                            executor.execute(j4bVar);
                        }
                    }
                }
                n(ze3Var, true);
            }
            return true;
        }
    }

    @Override
    public final bf3 c() {
        synchronized (this.b) {
            xe3 xe3Var = this.j;
            if (xe3Var == null) {
                if (this.d.isEmpty()) {
                    return null;
                }
                return (bf3) this.d.removeFirst();
            }
            throw xe3Var;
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
    public final void e(ze3 ze3Var) {
        boolean z;
        synchronized (this.b) {
            xe3 xe3Var = this.j;
            if (xe3Var == null) {
                if (ze3Var == this.i) {
                    z = true;
                } else {
                    z = false;
                }
                tjf.f(z);
                this.c.addLast(ze3Var);
                if (!this.c.isEmpty() && this.h > 0) {
                    this.b.notify();
                }
                this.i = null;
            } else {
                throw xe3Var;
            }
        }
    }

    public final void n(ze3 ze3Var, boolean z) {
        ze3Var.clear();
        int i = this.g;
        this.g = i + 1;
        this.e[i] = ze3Var;
        j4b j4bVar = this.q;
        Executor executor = this.o;
        if (z && j4bVar != null && executor != null) {
            executor.execute(j4bVar);
        }
    }

    public final void o(bf3 bf3Var) {
        synchronized (this.b) {
            bf3Var.clear();
            bf3[] bf3VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            bf3VarArr[i] = bf3Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }

    public final void p(final te3 te3Var, Executor executor) {
        synchronized (this.b) {
            this.o = executor;
            this.p = new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    te3 te3Var2 = te3Var;
                    switch (b) {
                        case 0:
                            te3Var2.a();
                            return;
                        default:
                            te3Var2.c();
                            return;
                    }
                }
            };
            this.q = new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    te3 te3Var2 = te3Var;
                    switch (b) {
                        case 0:
                            te3Var2.a();
                            return;
                        default:
                            te3Var2.c();
                            return;
                    }
                }
            };
        }
    }

    public final void q(int i) {
        boolean z;
        int i2 = this.g;
        ze3[] ze3VarArr = this.e;
        if (i2 == ze3VarArr.length) {
            z = true;
        } else {
            z = false;
        }
        tjf.q(z);
        for (ze3 ze3Var : ze3VarArr) {
            ze3Var.b(i);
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
