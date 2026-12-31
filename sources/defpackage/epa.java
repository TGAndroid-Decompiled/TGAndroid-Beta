package defpackage;

import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
public abstract class epa implements da3 {
    public final hg4 a;
    public final ia3[] e;
    public final ka3[] f;
    public int g;
    public int h;
    public ia3 i;
    public ga3 j;
    public boolean k;
    public boolean l;
    public int m;
    public Executor o;
    public dpa p;
    public dpa q;
    public final Object b = new Object();
    public long n = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public epa(ia3[] ia3VarArr, ka3[] ka3VarArr) {
        this.e = ia3VarArr;
        this.g = ia3VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = f();
        }
        this.f = ka3VarArr;
        this.h = ka3VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = g();
        }
        hg4 hg4Var = new hg4(this);
        this.a = hg4Var;
        hg4Var.start();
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
            a7i.q(z);
            this.n = j;
        }
    }

    @Override
    public final Object d() {
        boolean z;
        ia3 ia3Var;
        synchronized (this.b) {
            ga3 ga3Var = this.j;
            if (ga3Var == null) {
                if (this.i == null) {
                    z = true;
                } else {
                    z = false;
                }
                a7i.q(z);
                int i = this.g;
                if (i == 0) {
                    ia3Var = null;
                } else {
                    ia3[] ia3VarArr = this.e;
                    int i2 = i - 1;
                    this.g = i2;
                    ia3Var = ia3VarArr[i2];
                }
                this.i = ia3Var;
            } else {
                throw ga3Var;
            }
        }
        return ia3Var;
    }

    public ia3 f() {
        return new ia3(1, 0);
    }

    @Override
    public final void flush() {
        synchronized (this.b) {
            this.k = true;
            this.m = 0;
            ia3 ia3Var = this.i;
            if (ia3Var != null) {
                n(ia3Var, false);
                this.i = null;
            }
            while (!this.c.isEmpty()) {
                n((ia3) this.c.removeFirst(), false);
            }
            while (!this.d.isEmpty()) {
                ((ka3) this.d.removeFirst()).release();
            }
        }
    }

    public ka3 g() {
        return new SimpleDecoderOutputBuffer(new et3(this, (byte) 20));
    }

    public ga3 h(Throwable th) {
        return new Exception("Unexpected decode error", th);
    }

    public abstract ga3 i(ia3 ia3Var, ka3 ka3Var, boolean z);

    public final boolean j() {
        ga3 h;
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
            ia3 ia3Var = (ia3) this.c.removeFirst();
            ka3[] ka3VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            ka3 ka3Var = ka3VarArr[i];
            boolean z2 = this.k;
            this.k = false;
            if (ia3Var.isEndOfStream()) {
                ka3Var.addFlag(4);
            } else {
                ka3Var.timeUs = ia3Var.e;
                if (ia3Var.isFirstSample()) {
                    ka3Var.addFlag(134217728);
                }
                if (!l(ia3Var.e)) {
                    ka3Var.shouldBeSkipped = true;
                }
                try {
                    h = i(ia3Var, ka3Var, z2);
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
                    ka3Var.release();
                } else {
                    boolean z3 = ka3Var.shouldBeSkipped;
                    int i2 = this.m;
                    if (z3) {
                        this.m = i2 + 1;
                        ka3Var.release();
                    } else {
                        ka3Var.skippedOutputBufferCount = i2;
                        this.m = 0;
                        this.d.addLast(ka3Var);
                        dpa dpaVar = this.p;
                        Executor executor = this.o;
                        if (dpaVar != null && executor != null) {
                            executor.execute(dpaVar);
                        }
                    }
                }
                n(ia3Var, true);
            }
            return true;
        }
    }

    @Override
    public final ka3 c() {
        synchronized (this.b) {
            ga3 ga3Var = this.j;
            if (ga3Var == null) {
                if (this.d.isEmpty()) {
                    return null;
                }
                return (ka3) this.d.removeFirst();
            }
            throw ga3Var;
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
    public final void e(ia3 ia3Var) {
        boolean z;
        synchronized (this.b) {
            ga3 ga3Var = this.j;
            if (ga3Var == null) {
                if (ia3Var == this.i) {
                    z = true;
                } else {
                    z = false;
                }
                a7i.f(z);
                this.c.addLast(ia3Var);
                if (!this.c.isEmpty() && this.h > 0) {
                    this.b.notify();
                }
                this.i = null;
            } else {
                throw ga3Var;
            }
        }
    }

    public final void n(ia3 ia3Var, boolean z) {
        ia3Var.clear();
        int i = this.g;
        this.g = i + 1;
        this.e[i] = ia3Var;
        dpa dpaVar = this.q;
        Executor executor = this.o;
        if (z && dpaVar != null && executor != null) {
            executor.execute(dpaVar);
        }
    }

    public final void o(ka3 ka3Var) {
        synchronized (this.b) {
            ka3Var.clear();
            ka3[] ka3VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            ka3VarArr[i] = ka3Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }

    public final void p(final ca3 ca3Var, Executor executor) {
        synchronized (this.b) {
            this.o = executor;
            this.p = new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    ca3 ca3Var2 = ca3Var;
                    switch (b) {
                        case 0:
                            ca3Var2.a();
                            return;
                        default:
                            ca3Var2.c();
                            return;
                    }
                }
            };
            this.q = new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    ca3 ca3Var2 = ca3Var;
                    switch (b) {
                        case 0:
                            ca3Var2.a();
                            return;
                        default:
                            ca3Var2.c();
                            return;
                    }
                }
            };
        }
    }

    public final void q(int i) {
        boolean z;
        int i2 = this.g;
        ia3[] ia3VarArr = this.e;
        if (i2 == ia3VarArr.length) {
            z = true;
        } else {
            z = false;
        }
        a7i.q(z);
        for (ia3 ia3Var : ia3VarArr) {
            ia3Var.b(i);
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
