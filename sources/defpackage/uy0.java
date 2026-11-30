package defpackage;

import android.os.SystemClock;
public final class uy0 implements ou7 {
    public long a;
    public long b;
    public Object c;
    public Object d;

    public uy0(long j, int i) {
        boolean z;
        if (((nj) this.c) == null) {
            z = true;
        } else {
            z = false;
        }
        u0f.p(z);
        this.a = j;
        this.b = j + i;
    }

    @Override
    public final r2a D() {
        boolean z;
        if (this.a != -1) {
            z = true;
        } else {
            z = false;
        }
        u0f.p(z);
        return new qc0((hl4) this.c, this.a, (byte) 1);
    }

    public final hb4 a(int i, long j) {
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
        hb4 hb4Var = (hb4) this.c;
        if (z) {
            str = "opened";
        } else {
            str = "neighbour";
        }
        return new hb4(hb4Var.a, hb4Var.b, str);
    }

    public final void b(Exception exc) {
        boolean z;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.c) == null) {
            this.c = exc;
        }
        if (this.a == -9223372036854775807L) {
            ((m40) ((va3) this.d).r).getClass();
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
    public final long p(ob3 ob3Var) {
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
        long[] jArr = (long[]) ((uh2) this.d).b;
        this.b = jArr[egc.f(jArr, j, true)];
    }

    public uy0(Object obj, Object obj2, long j, long j2) {
        this.c = obj;
        this.d = obj2;
        this.a = j;
        this.b = j2;
    }

    public uy0(va3 va3Var) {
        this.d = va3Var;
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
    }
}
