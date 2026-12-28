package defpackage;

import android.os.SystemClock;
public final class j01 implements a08 {
    public long a;
    public long b;
    public Object c;
    public Object d;

    public j01(long j, int i) {
        boolean z;
        if (((tk) this.c) == null) {
            z = true;
        } else {
            z = false;
        }
        evh.q(z);
        this.a = j;
        this.b = j + i;
    }

    @Override
    public final void L0(long j) {
        long[] jArr = (long[]) ((jf4) this.d).b;
        this.b = jArr[t7f.f(jArr, j, true)];
    }

    @Override
    public final f7a U() {
        boolean z;
        if (this.a != -1) {
            z = true;
        } else {
            z = false;
        }
        evh.q(z);
        return new pe0((yo4) this.c, this.a, (byte) 1);
    }

    public final ve4 a(int i, long j) {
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
        ve4 ve4Var = (ve4) this.c;
        if (z) {
            str = "opened";
        } else {
            str = "neighbour";
        }
        return new ve4(ve4Var.a, ve4Var.b, str);
    }

    public final void b(Exception exc) {
        boolean z;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.c) == null) {
            this.c = exc;
        }
        if (this.a == -9223372036854775807L) {
            ((p60) ((rc3) this.d).r).getClass();
            synchronized (n60.s) {
                if (n60.u > 0) {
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
    public final long i(sd3 sd3Var) {
        long j = this.b;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.b = -1L;
        return j2;
    }

    public j01(Object obj, Object obj2, long j, long j2) {
        this.c = obj;
        this.d = obj2;
        this.a = j;
        this.b = j2;
    }

    public j01(rc3 rc3Var) {
        this.d = rc3Var;
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
    }
}
