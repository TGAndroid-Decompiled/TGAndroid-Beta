package defpackage;

import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
public abstract class bua implements rb3 {
    public final ki4 a;
    public final wb3[] e;
    public final yb3[] f;
    public int g;
    public int h;
    public wb3 i;
    public ub3 j;
    public boolean k;
    public boolean l;
    public int m;
    public Executor o;
    public aua p;
    public aua q;
    public final Object b = new Object();
    public long n = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public bua(wb3[] wb3VarArr, yb3[] yb3VarArr) {
        this.e = wb3VarArr;
        this.g = wb3VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = f();
        }
        this.f = yb3VarArr;
        this.h = yb3VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = g();
        }
        ki4 ki4Var = new ki4(this);
        this.a = ki4Var;
        ki4Var.start();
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
            evh.q(z);
            this.n = j;
        }
    }

    @Override
    public final Object d() {
        boolean z;
        wb3 wb3Var;
        synchronized (this.b) {
            ub3 ub3Var = this.j;
            if (ub3Var == null) {
                if (this.i == null) {
                    z = true;
                } else {
                    z = false;
                }
                evh.q(z);
                int i = this.g;
                if (i == 0) {
                    wb3Var = null;
                } else {
                    wb3[] wb3VarArr = this.e;
                    int i2 = i - 1;
                    this.g = i2;
                    wb3Var = wb3VarArr[i2];
                }
                this.i = wb3Var;
            } else {
                throw ub3Var;
            }
        }
        return wb3Var;
    }

    public wb3 f() {
        return new wb3(1, 0);
    }

    @Override
    public final void flush() {
        synchronized (this.b) {
            this.k = true;
            this.m = 0;
            wb3 wb3Var = this.i;
            if (wb3Var != null) {
                n(wb3Var, false);
                this.i = null;
            }
            while (!this.c.isEmpty()) {
                n((wb3) this.c.removeFirst(), false);
            }
            while (!this.d.isEmpty()) {
                ((yb3) this.d.removeFirst()).release();
            }
        }
    }

    public yb3 g() {
        return new SimpleDecoderOutputBuffer(new tu3(this, (byte) 20));
    }

    public ub3 h(Throwable th) {
        return new Exception("Unexpected decode error", th);
    }

    public abstract ub3 i(wb3 wb3Var, yb3 yb3Var, boolean z);

    public final boolean j() {
        ub3 h;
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
            wb3 wb3Var = (wb3) this.c.removeFirst();
            yb3[] yb3VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            yb3 yb3Var = yb3VarArr[i];
            boolean z2 = this.k;
            this.k = false;
            if (wb3Var.isEndOfStream()) {
                yb3Var.addFlag(4);
            } else {
                yb3Var.timeUs = wb3Var.e;
                if (wb3Var.isFirstSample()) {
                    yb3Var.addFlag(134217728);
                }
                if (!l(wb3Var.e)) {
                    yb3Var.shouldBeSkipped = true;
                }
                try {
                    h = i(wb3Var, yb3Var, z2);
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
                    yb3Var.release();
                } else {
                    boolean z3 = yb3Var.shouldBeSkipped;
                    int i2 = this.m;
                    if (z3) {
                        this.m = i2 + 1;
                        yb3Var.release();
                    } else {
                        yb3Var.skippedOutputBufferCount = i2;
                        this.m = 0;
                        this.d.addLast(yb3Var);
                        aua auaVar = this.p;
                        Executor executor = this.o;
                        if (auaVar != null && executor != null) {
                            executor.execute(auaVar);
                        }
                    }
                }
                n(wb3Var, true);
            }
            return true;
        }
    }

    @Override
    public final yb3 c() {
        synchronized (this.b) {
            ub3 ub3Var = this.j;
            if (ub3Var == null) {
                if (this.d.isEmpty()) {
                    return null;
                }
                return (yb3) this.d.removeFirst();
            }
            throw ub3Var;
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
    public final void e(wb3 wb3Var) {
        boolean z;
        synchronized (this.b) {
            ub3 ub3Var = this.j;
            if (ub3Var == null) {
                if (wb3Var == this.i) {
                    z = true;
                } else {
                    z = false;
                }
                evh.f(z);
                this.c.addLast(wb3Var);
                if (!this.c.isEmpty() && this.h > 0) {
                    this.b.notify();
                }
                this.i = null;
            } else {
                throw ub3Var;
            }
        }
    }

    public final void n(wb3 wb3Var, boolean z) {
        wb3Var.clear();
        int i = this.g;
        this.g = i + 1;
        this.e[i] = wb3Var;
        aua auaVar = this.q;
        Executor executor = this.o;
        if (z && auaVar != null && executor != null) {
            executor.execute(auaVar);
        }
    }

    public final void o(yb3 yb3Var) {
        synchronized (this.b) {
            yb3Var.clear();
            yb3[] yb3VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            yb3VarArr[i] = yb3Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }

    public final void p(final qb3 qb3Var, Executor executor) {
        synchronized (this.b) {
            this.o = executor;
            this.p = new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    qb3 qb3Var2 = qb3Var;
                    switch (b) {
                        case 0:
                            qb3Var2.a();
                            return;
                        default:
                            qb3Var2.b();
                            return;
                    }
                }
            };
            this.q = new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    qb3 qb3Var2 = qb3Var;
                    switch (b) {
                        case 0:
                            qb3Var2.a();
                            return;
                        default:
                            qb3Var2.b();
                            return;
                    }
                }
            };
        }
    }

    public final void q(int i) {
        boolean z;
        int i2 = this.g;
        wb3[] wb3VarArr = this.e;
        if (i2 == wb3VarArr.length) {
            z = true;
        } else {
            z = false;
        }
        evh.q(z);
        for (wb3 wb3Var : wb3VarArr) {
            wb3Var.b(i);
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
