package defpackage;

import android.os.SystemClock;
public final class ji2 implements xy6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((dzb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    @Override
    public final void b(bv8 bv8Var) {
        if (this.c) {
            a(p());
        }
        this.e = bv8Var;
    }

    public final void c() {
        if (!this.c) {
            ((dzb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
            this.c = true;
        }
    }

    @Override
    public final bv8 j() {
        return (bv8) this.e;
    }

    @Override
    public final long p() {
        long j;
        long j2 = this.a;
        if (this.c) {
            ((dzb) this.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
            bv8 bv8Var = (bv8) this.e;
            if (bv8Var.a == 1.0f) {
                j = ovc.X(elapsedRealtime);
            } else {
                j = elapsedRealtime * bv8Var.c;
            }
            return j + j2;
        }
        return j2;
    }

    @Override
    public final boolean r() {
        return false;
    }
}
