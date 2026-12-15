package defpackage;

import android.os.SystemClock;
public final class gh2 implements xs6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((pqb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    @Override
    public final void b(fo8 fo8Var) {
        if (this.c) {
            a(f());
        }
        this.e = fo8Var;
    }

    public final void c() {
        if (!this.c) {
            ((pqb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
            this.c = true;
        }
    }

    @Override
    public final fo8 e() {
        return (fo8) this.e;
    }

    @Override
    public final long f() {
        long j;
        long j2 = this.a;
        if (this.c) {
            ((pqb) this.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
            fo8 fo8Var = (fo8) this.e;
            if (fo8Var.a == 1.0f) {
                j = gmc.T(elapsedRealtime);
            } else {
                j = elapsedRealtime * fo8Var.c;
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
