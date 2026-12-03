package defpackage;

import android.os.SystemClock;
public final class qg2 implements hq6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((rmb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (!this.c) {
            ((rmb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
            this.c = true;
        }
    }

    @Override
    public final void c(uk8 uk8Var) {
        if (this.c) {
            a(j());
        }
        this.e = uk8Var;
    }

    @Override
    public final uk8 i() {
        return (uk8) this.e;
    }

    @Override
    public final long j() {
        long j;
        long j2 = this.a;
        if (this.c) {
            ((rmb) this.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
            uk8 uk8Var = (uk8) this.e;
            if (uk8Var.a == 1.0f) {
                j = hic.T(elapsedRealtime);
            } else {
                j = elapsedRealtime * uk8Var.c;
            }
            return j + j2;
        }
        return j2;
    }

    @Override
    public final boolean k() {
        return false;
    }
}
