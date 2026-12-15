package defpackage;

import android.os.SystemClock;
public final class gh2 implements zs6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((wqb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    @Override
    public final void b(io8 io8Var) {
        if (this.c) {
            a(f());
        }
        this.e = io8Var;
    }

    public final void c() {
        if (!this.c) {
            ((wqb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
            this.c = true;
        }
    }

    @Override
    public final io8 e() {
        return (io8) this.e;
    }

    @Override
    public final long f() {
        long j;
        long j2 = this.a;
        if (this.c) {
            ((wqb) this.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
            io8 io8Var = (io8) this.e;
            if (io8Var.a == 1.0f) {
                j = nmc.T(elapsedRealtime);
            } else {
                j = elapsedRealtime * io8Var.c;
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
