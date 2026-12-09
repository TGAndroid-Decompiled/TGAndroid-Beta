package defpackage;

import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
public abstract class kua implements wb3 {
    public final ch4 a;
    public final bc3[] e;
    public final dc3[] f;
    public int g;
    public int h;
    public bc3 i;
    public zb3 j;
    public boolean k;
    public boolean l;
    public int m;
    public Executor o;
    public jua p;
    public jua q;
    public final Object b = new Object();
    public long n = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public kua(bc3[] bc3VarArr, dc3[] dc3VarArr) {
        this.e = bc3VarArr;
        this.g = bc3VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = f();
        }
        this.f = dc3VarArr;
        this.h = dc3VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = g();
        }
        ch4 ch4Var = new ch4(this);
        this.a = ch4Var;
        ch4Var.start();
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
            p5f.p(z);
            this.n = j;
        }
    }

    @Override
    public final Object d() {
        boolean z;
        bc3 bc3Var;
        synchronized (this.b) {
            zb3 zb3Var = this.j;
            if (zb3Var == null) {
                if (this.i == null) {
                    z = true;
                } else {
                    z = false;
                }
                p5f.p(z);
                int i = this.g;
                if (i == 0) {
                    bc3Var = null;
                } else {
                    bc3[] bc3VarArr = this.e;
                    int i2 = i - 1;
                    this.g = i2;
                    bc3Var = bc3VarArr[i2];
                }
                this.i = bc3Var;
            } else {
                throw zb3Var;
            }
        }
        return bc3Var;
    }

    public bc3 f() {
        return new bc3(1, 0);
    }

    @Override
    public final void flush() {
        synchronized (this.b) {
            this.k = true;
            this.m = 0;
            bc3 bc3Var = this.i;
            if (bc3Var != null) {
                n(bc3Var, false);
                this.i = null;
            }
            while (!this.c.isEmpty()) {
                n((bc3) this.c.removeFirst(), false);
            }
            while (!this.d.isEmpty()) {
                ((dc3) this.d.removeFirst()).release();
            }
        }
    }

    public dc3 g() {
        return new SimpleDecoderOutputBuffer(new nw3(this, (byte) 18));
    }

    public zb3 h(Throwable th) {
        return new Exception("Unexpected decode error", th);
    }

    public abstract zb3 i(bc3 bc3Var, dc3 dc3Var, boolean z);

    public final boolean j() {
        zb3 h;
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
            bc3 bc3Var = (bc3) this.c.removeFirst();
            dc3[] dc3VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            dc3 dc3Var = dc3VarArr[i];
            boolean z2 = this.k;
            this.k = false;
            if (bc3Var.isEndOfStream()) {
                dc3Var.addFlag(4);
            } else {
                dc3Var.timeUs = bc3Var.e;
                if (bc3Var.isFirstSample()) {
                    dc3Var.addFlag(134217728);
                }
                if (!l(bc3Var.e)) {
                    dc3Var.shouldBeSkipped = true;
                }
                try {
                    h = i(bc3Var, dc3Var, z2);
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
                    dc3Var.release();
                } else {
                    boolean z3 = dc3Var.shouldBeSkipped;
                    int i2 = this.m;
                    if (z3) {
                        this.m = i2 + 1;
                        dc3Var.release();
                    } else {
                        dc3Var.skippedOutputBufferCount = i2;
                        this.m = 0;
                        this.d.addLast(dc3Var);
                        jua juaVar = this.p;
                        Executor executor = this.o;
                        if (juaVar != null && executor != null) {
                            executor.execute(juaVar);
                        }
                    }
                }
                n(bc3Var, true);
            }
            return true;
        }
    }

    @Override
    public final dc3 c() {
        synchronized (this.b) {
            zb3 zb3Var = this.j;
            if (zb3Var == null) {
                if (this.d.isEmpty()) {
                    return null;
                }
                return (dc3) this.d.removeFirst();
            }
            throw zb3Var;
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
    public final void e(bc3 bc3Var) {
        boolean z;
        synchronized (this.b) {
            zb3 zb3Var = this.j;
            if (zb3Var == null) {
                if (bc3Var == this.i) {
                    z = true;
                } else {
                    z = false;
                }
                p5f.f(z);
                this.c.addLast(bc3Var);
                if (!this.c.isEmpty() && this.h > 0) {
                    this.b.notify();
                }
                this.i = null;
            } else {
                throw zb3Var;
            }
        }
    }

    public final void n(bc3 bc3Var, boolean z) {
        bc3Var.clear();
        int i = this.g;
        this.g = i + 1;
        this.e[i] = bc3Var;
        jua juaVar = this.q;
        Executor executor = this.o;
        if (z && juaVar != null && executor != null) {
            executor.execute(juaVar);
        }
    }

    public final void o(dc3 dc3Var) {
        synchronized (this.b) {
            dc3Var.clear();
            dc3[] dc3VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            dc3VarArr[i] = dc3Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }

    public final void p(final vb3 vb3Var, Executor executor) {
        synchronized (this.b) {
            this.o = executor;
            this.p = new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    vb3 vb3Var2 = vb3Var;
                    switch (b) {
                        case 0:
                            vb3Var2.a();
                            return;
                        default:
                            vb3Var2.b();
                            return;
                    }
                }
            };
            this.q = new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    vb3 vb3Var2 = vb3Var;
                    switch (b) {
                        case 0:
                            vb3Var2.a();
                            return;
                        default:
                            vb3Var2.b();
                            return;
                    }
                }
            };
        }
    }

    public final void q(int i) {
        boolean z;
        int i2 = this.g;
        bc3[] bc3VarArr = this.e;
        if (i2 == bc3VarArr.length) {
            z = true;
        } else {
            z = false;
        }
        p5f.p(z);
        for (bc3 bc3Var : bc3VarArr) {
            bc3Var.b(i);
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
