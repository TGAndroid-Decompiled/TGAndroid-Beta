package defpackage;

import android.os.SystemClock;
public final class ej2 implements a07 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    @Override
    public final void a(jw8 jw8Var) {
        if (this.c) {
            b(o());
        }
        this.e = jw8Var;
    }

    public final void b(long j) {
        this.a = j;
        if (this.c) {
            ((y0c) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    public final void c() {
        if (!this.c) {
            ((y0c) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
            this.c = true;
        }
    }

    @Override
    public final jw8 k() {
        return (jw8) this.e;
    }

    @Override
    public final long o() {
        long j;
        long j2 = this.a;
        if (this.c) {
            ((y0c) this.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
            jw8 jw8Var = (jw8) this.e;
            if (jw8Var.a == 1.0f) {
                j = ghe.X(elapsedRealtime);
            } else {
                j = elapsedRealtime * jw8Var.c;
            }
            return j + j2;
        }
        return j2;
    }

    @Override
    public final boolean q() {
        return false;
    }
}
