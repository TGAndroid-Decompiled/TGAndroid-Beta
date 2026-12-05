package defpackage;

import android.os.SystemClock;
public final class pg2 implements sq6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((eob) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (!this.c) {
            ((eob) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
            this.c = true;
        }
    }

    @Override
    public final void c(bm8 bm8Var) {
        if (this.c) {
            a(j());
        }
        this.e = bm8Var;
    }

    @Override
    public final bm8 i() {
        return (bm8) this.e;
    }

    @Override
    public final long j() {
        long j;
        long j2 = this.a;
        if (this.c) {
            ((eob) this.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
            bm8 bm8Var = (bm8) this.e;
            if (bm8Var.a == 1.0f) {
                j = wjc.T(elapsedRealtime);
            } else {
                j = elapsedRealtime * bm8Var.c;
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
