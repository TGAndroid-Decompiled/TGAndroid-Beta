package defpackage;

import android.os.SystemClock;
public final class ff2 implements mq6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((xjb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    @Override
    public final void b(xk8 xk8Var) {
        if (this.c) {
            a(q());
        }
        this.e = xk8Var;
    }

    public final void c() {
        if (!this.c) {
            ((xjb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
            this.c = true;
        }
    }

    @Override
    public final xk8 j() {
        return (xk8) this.e;
    }

    @Override
    public final long q() {
        long j;
        long j2 = this.a;
        if (this.c) {
            ((xjb) this.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
            xk8 xk8Var = (xk8) this.e;
            if (xk8Var.a == 1.0f) {
                j = pjf.X(elapsedRealtime);
            } else {
                j = elapsedRealtime * xk8Var.c;
            }
            return j + j2;
        }
        return j2;
    }

    @Override
    public final boolean s() {
        return false;
    }
}
