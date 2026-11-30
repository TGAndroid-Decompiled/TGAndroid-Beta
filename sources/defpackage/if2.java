package defpackage;

import android.os.SystemClock;
public final class if2 implements mn6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((ljb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (!this.c) {
            ((ljb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
            this.c = true;
        }
    }

    @Override
    public final void c(qh8 qh8Var) {
        if (this.c) {
            a(g());
        }
        this.e = qh8Var;
    }

    @Override
    public final qh8 f() {
        return (qh8) this.e;
    }

    @Override
    public final long g() {
        long j;
        long j2 = this.a;
        if (this.c) {
            ((ljb) this.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
            qh8 qh8Var = (qh8) this.e;
            if (qh8Var.a == 1.0f) {
                j = xec.T(elapsedRealtime);
            } else {
                j = elapsedRealtime * qh8Var.c;
            }
            return j + j2;
        }
        return j2;
    }

    @Override
    public final boolean h() {
        return false;
    }
}
