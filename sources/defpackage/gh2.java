package defpackage;

import android.os.SystemClock;
public final class gh2 implements at6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((arb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    @Override
    public final void b(jo8 jo8Var) {
        if (this.c) {
            a(f());
        }
        this.e = jo8Var;
    }

    public final void c() {
        if (!this.c) {
            ((arb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
            this.c = true;
        }
    }

    @Override
    public final jo8 e() {
        return (jo8) this.e;
    }

    @Override
    public final long f() {
        long j;
        long j2 = this.a;
        if (this.c) {
            ((arb) this.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
            jo8 jo8Var = (jo8) this.e;
            if (jo8Var.a == 1.0f) {
                j = pmc.T(elapsedRealtime);
            } else {
                j = elapsedRealtime * jo8Var.c;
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
