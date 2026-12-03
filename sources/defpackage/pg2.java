package defpackage;

import android.os.SystemClock;
public final class pg2 implements fq6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((qmb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (!this.c) {
            ((qmb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
            this.c = true;
        }
    }

    @Override
    public final void c(tk8 tk8Var) {
        if (this.c) {
            a(j());
        }
        this.e = tk8Var;
    }

    @Override
    public final tk8 i() {
        return (tk8) this.e;
    }

    @Override
    public final long j() {
        long j;
        long j2 = this.a;
        if (this.c) {
            ((qmb) this.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
            tk8 tk8Var = (tk8) this.e;
            if (tk8Var.a == 1.0f) {
                j = gic.T(elapsedRealtime);
            } else {
                j = elapsedRealtime * tk8Var.c;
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
