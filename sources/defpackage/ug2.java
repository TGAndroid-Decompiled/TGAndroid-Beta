package defpackage;

import android.os.SystemClock;
public final class ug2 implements yq6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((mob) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (!this.c) {
            ((mob) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
            this.c = true;
        }
    }

    @Override
    public final void c(im8 im8Var) {
        if (this.c) {
            a(k());
        }
        this.e = im8Var;
    }

    @Override
    public final im8 j() {
        return (im8) this.e;
    }

    @Override
    public final long k() {
        long j;
        long j2 = this.a;
        if (this.c) {
            ((mob) this.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
            im8 im8Var = (im8) this.e;
            if (im8Var.a == 1.0f) {
                j = dkc.T(elapsedRealtime);
            } else {
                j = elapsedRealtime * im8Var.c;
            }
            return j + j2;
        }
        return j2;
    }

    @Override
    public final boolean l() {
        return false;
    }
}
