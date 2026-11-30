package defpackage;

import android.os.SystemClock;
public final class uy0 implements gt7 {
    public long a;
    public long b;
    public Object c;
    public Object d;

    public uy0(long j, int i) {
        boolean z;
        if (((mj) this.c) == null) {
            z = true;
        } else {
            z = false;
        }
        yye.p(z);
        this.a = j;
        this.b = j + i;
    }

    @Override
    public final k1a C() {
        boolean z;
        if (this.a != -1) {
            z = true;
        } else {
            z = false;
        }
        yye.p(z);
        return new qc0((cl4) this.c, this.a, (byte) 1);
    }

    public final bb4 a(int i, long j) {
        boolean z;
        String str;
        boolean z2;
        if (j != 0 && j == this.a) {
            z = true;
        } else {
            z = false;
        }
        for (int i2 : (int[]) this.d) {
            if (i2 == i) {
                z2 = true;
            } else {
                z2 = false;
            }
            z |= z2;
        }
        bb4 bb4Var = (bb4) this.c;
        if (z) {
            str = "opened";
        } else {
            str = "neighbour";
        }
        return new bb4(bb4Var.a, bb4Var.b, str);
    }

    public final void b(Exception exc) {
        boolean z;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.c) == null) {
            this.c = exc;
        }
        if (this.a == -9223372036854775807L) {
            ((m40) ((sa3) this.d).r).getClass();
            synchronized (k40.s) {
                if (k40.u > 0) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (!z) {
                this.a = 200 + elapsedRealtime;
            }
        }
        long j = this.a;
        if (j != -9223372036854775807L && elapsedRealtime >= j) {
            Exception exc2 = (Exception) this.c;
            if (exc2 != exc) {
                exc2.addSuppressed(exc);
            }
            Exception exc3 = (Exception) this.c;
            this.c = null;
            this.a = -9223372036854775807L;
            this.b = -9223372036854775807L;
            throw exc3;
        }
        this.b = elapsedRealtime + 50;
    }

    @Override
    public final long p(lb3 lb3Var) {
        long j = this.b;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.b = -1L;
        return j2;
    }

    @Override
    public final void p0(long j) {
        long[] jArr = (long[]) ((th2) this.d).b;
        this.b = jArr[xec.f(jArr, j, true)];
    }

    public uy0(Object obj, Object obj2, long j, long j2) {
        this.c = obj;
        this.d = obj2;
        this.a = j;
        this.b = j2;
    }

    public uy0(sa3 sa3Var) {
        this.d = sa3Var;
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
    }
}
