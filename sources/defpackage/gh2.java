package defpackage;

import android.os.SystemClock;
public final class gh2 implements ct6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((crb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    @Override
    public final void b(lo8 lo8Var) {
        if (this.c) {
            a(f());
        }
        this.e = lo8Var;
    }

    public final void c() {
        if (!this.c) {
            ((crb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
            this.c = true;
        }
    }

    @Override
    public final lo8 e() {
        return (lo8) this.e;
    }

    @Override
    public final long f() {
        long j;
        long j2 = this.a;
        if (this.c) {
            ((crb) this.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
            lo8 lo8Var = (lo8) this.e;
            if (lo8Var.a == 1.0f) {
                j = smc.T(elapsedRealtime);
            } else {
                j = elapsedRealtime * lo8Var.c;
            }
            return j + j2;
        }
        return j2;
    }

    @Override
    public final boolean g() {
        return false;
    }
}
