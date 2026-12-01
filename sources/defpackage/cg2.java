package defpackage;

import android.os.SystemClock;
public final class cg2 implements mp6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((ylb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (!this.c) {
            ((ylb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
            this.c = true;
        }
    }

    @Override
    public final void c(ek8 ek8Var) {
        if (this.c) {
            a(j());
        }
        this.e = ek8Var;
    }

    @Override
    public final ek8 i() {
        return (ek8) this.e;
    }

    @Override
    public final long j() {
        long j;
        long j2 = this.a;
        if (this.c) {
            ((ylb) this.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
            ek8 ek8Var = (ek8) this.e;
            if (ek8Var.a == 1.0f) {
                j = mhc.T(elapsedRealtime);
            } else {
                j = elapsedRealtime * ek8Var.c;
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
