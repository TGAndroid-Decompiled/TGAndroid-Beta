package defpackage;

import android.os.SystemClock;
public final class sg2 implements ju6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((irb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (!this.c) {
            ((irb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
            this.c = true;
        }
    }

    @Override
    public final void c(rp8 rp8Var) {
        if (this.c) {
            a(o());
        }
        this.e = rp8Var;
    }

    @Override
    public final rp8 j() {
        return (rp8) this.e;
    }

    @Override
    public final long o() {
        long j;
        long j2 = this.a;
        if (this.c) {
            ((irb) this.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
            rp8 rp8Var = (rp8) this.e;
            if (rp8Var.a == 1.0f) {
                j = lbf.X(elapsedRealtime);
            } else {
                j = elapsedRealtime * rp8Var.c;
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
