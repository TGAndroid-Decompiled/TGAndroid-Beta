package defpackage;

import android.os.SystemClock;
public final class q11 implements v78 {
    public long a;
    public long b;
    public Object c;
    public Object d;

    public q11(long j, int i) {
        boolean z;
        if (((il) this.c) == null) {
            z = true;
        } else {
            z = false;
        }
        alf.q(z);
        this.a = j;
        this.b = j + i;
    }

    public final vi4 a(int i, long j) {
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
        vi4 vi4Var = (vi4) this.c;
        if (z) {
            str = "opened";
        } else {
            str = "neighbour";
        }
        return new vi4(vi4Var.a, vi4Var.b, str);
    }

    @Override
    public final void a1(long j) {
        long[] jArr = (long[]) ((ct4) this.d).b;
        this.b = jArr[ayc.f(jArr, j, true)];
    }

    public final void b(Exception exc) {
        boolean z;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.c) == null) {
            this.c = exc;
        }
        if (this.a == -9223372036854775807L) {
            ((g70) ((wf3) this.d).r).getClass();
            synchronized (e70.s) {
                if (e70.u > 0) {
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
    public final iha f0() {
        boolean z;
        if (this.a != -1) {
            z = true;
        } else {
            z = false;
        }
        alf.q(z);
        return new kf0((dt4) this.c, this.a, (byte) 1);
    }

    @Override
    public final long u(xg3 xg3Var) {
        long j = this.b;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.b = -1L;
        return j2;
    }

    public q11(Object obj, Object obj2, long j, long j2) {
        this.c = obj;
        this.d = obj2;
        this.a = j;
        this.b = j2;
    }

    public q11(wf3 wf3Var) {
        this.d = wf3Var;
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
    }
}
