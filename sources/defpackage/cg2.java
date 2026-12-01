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
            ((ulb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (!this.c) {
            ((ulb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
            this.c = true;
        }
    }

    @Override
    public final void c(ak8 ak8Var) {
        if (this.c) {
            a(j());
        }
        this.e = ak8Var;
    }

    @Override
    public final ak8 i() {
        return (ak8) this.e;
    }

    @Override
    public final long j() {
        long j;
        long j2 = this.a;
        if (this.c) {
            ((ulb) this.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
            ak8 ak8Var = (ak8) this.e;
            if (ak8Var.a == 1.0f) {
                j = ghc.T(elapsedRealtime);
            } else {
                j = elapsedRealtime * ak8Var.c;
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
