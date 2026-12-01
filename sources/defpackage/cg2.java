package defpackage;

import android.os.SystemClock;
public final class cg2 implements np6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((xlb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (!this.c) {
            ((xlb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
            this.c = true;
        }
    }

    @Override
    public final void c(ck8 ck8Var) {
        if (this.c) {
            a(j());
        }
        this.e = ck8Var;
    }

    @Override
    public final ck8 i() {
        return (ck8) this.e;
    }

    @Override
    public final long j() {
        long j;
        long j2 = this.a;
        if (this.c) {
            ((xlb) this.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
            ck8 ck8Var = (ck8) this.e;
            if (ck8Var.a == 1.0f) {
                j = jhc.T(elapsedRealtime);
            } else {
                j = elapsedRealtime * ck8Var.c;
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
