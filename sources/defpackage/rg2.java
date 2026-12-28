package defpackage;

import android.os.SystemClock;
public final class rg2 implements ct6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((apb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (!this.c) {
            ((apb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
            this.c = true;
        }
    }

    @Override
    public final void c(zn8 zn8Var) {
        if (this.c) {
            a(o());
        }
        this.e = zn8Var;
    }

    @Override
    public final zn8 j() {
        return (zn8) this.e;
    }

    @Override
    public final long o() {
        long j;
        long j2 = this.a;
        if (this.c) {
            ((apb) this.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
            zn8 zn8Var = (zn8) this.e;
            if (zn8Var.a == 1.0f) {
                j = t7f.X(elapsedRealtime);
            } else {
                j = elapsedRealtime * zn8Var.c;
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
