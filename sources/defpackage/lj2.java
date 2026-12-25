package defpackage;

import android.os.SystemClock;
public final class lj2 implements tz6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((yzb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    @Override
    public final void b(ov8 ov8Var) {
        if (this.c) {
            a(p());
        }
        this.e = ov8Var;
    }

    public final void c() {
        if (!this.c) {
            ((yzb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
            this.c = true;
        }
    }

    @Override
    public final ov8 j() {
        return (ov8) this.e;
    }

    @Override
    public final long p() {
        long j;
        long j2 = this.a;
        if (this.c) {
            ((yzb) this.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
            ov8 ov8Var = (ov8) this.e;
            if (ov8Var.a == 1.0f) {
                j = swc.X(elapsedRealtime);
            } else {
                j = elapsedRealtime * ov8Var.c;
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
