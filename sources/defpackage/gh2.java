package defpackage;

import android.os.SystemClock;
public final class gh2 implements eu6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((itb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    @Override
    public final void b(bq8 bq8Var) {
        if (this.c) {
            a(g());
        }
        this.e = bq8Var;
    }

    public final void c() {
        if (!this.c) {
            ((itb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
            this.c = true;
        }
    }

    @Override
    public final bq8 f() {
        return (bq8) this.e;
    }

    @Override
    public final long g() {
        long j;
        long j2 = this.a;
        if (this.c) {
            ((itb) this.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
            bq8 bq8Var = (bq8) this.e;
            if (bq8Var.a == 1.0f) {
                j = spc.T(elapsedRealtime);
            } else {
                j = elapsedRealtime * bq8Var.c;
            }
            return j + j2;
        }
        return j2;
    }

    @Override
    public final boolean h() {
        return false;
    }
}
