package defpackage;

import android.os.SystemClock;
public final class nj2 implements i07 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((f1c) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    @Override
    public final void b(ow8 ow8Var) {
        if (this.c) {
            a(p());
        }
        this.e = ow8Var;
    }

    public final void c() {
        if (!this.c) {
            ((f1c) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
            this.c = true;
        }
    }

    @Override
    public final ow8 j() {
        return (ow8) this.e;
    }

    @Override
    public final long p() {
        long j;
        long j2 = this.a;
        if (this.c) {
            ((f1c) this.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
            ow8 ow8Var = (ow8) this.e;
            if (ow8Var.a == 1.0f) {
                j = ayc.X(elapsedRealtime);
            } else {
                j = elapsedRealtime * ow8Var.c;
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
