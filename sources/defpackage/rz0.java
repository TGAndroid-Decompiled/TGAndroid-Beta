package defpackage;

import android.os.SystemClock;
public final class rz0 implements iw7 {
    public long a;
    public long b;
    public Object c;
    public Object d;

    public rz0(long j, int i) {
        boolean z;
        if (((uj) this.c) == null) {
            z = true;
        } else {
            z = false;
        }
        v2f.p(z);
        this.a = j;
        this.b = j + i;
    }

    @Override
    public final j4a D() {
        boolean z;
        if (this.a != -1) {
            z = true;
        } else {
            z = false;
        }
        v2f.p(z);
        return new nd0((ym4) this.c, this.a, (byte) 1);
    }

    public final wc4 a(int i, long j) {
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
        wc4 wc4Var = (wc4) this.c;
        if (z) {
            str = "opened";
        } else {
            str = "neighbour";
        }
        return new wc4(wc4Var.a, wc4Var.b, str);
    }

    public final void b(Exception exc) {
        boolean z;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.c) == null) {
            this.c = exc;
        }
        if (this.a == -9223372036854775807L) {
            ((j50) ((ic3) this.d).r).getClass();
            synchronized (h50.s) {
                if (h50.u > 0) {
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
    public final long o(bd3 bd3Var) {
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
        long[] jArr = (long[]) ((m17) this.d).b;
        this.b = jArr[gic.f(jArr, j, true)];
    }

    public rz0(Object obj, Object obj2, long j, long j2) {
        this.c = obj;
        this.d = obj2;
        this.a = j;
        this.b = j2;
    }

    public rz0(ic3 ic3Var) {
        this.d = ic3Var;
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
    }
}
