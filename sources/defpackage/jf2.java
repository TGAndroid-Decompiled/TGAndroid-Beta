package defpackage;

import android.os.SystemClock;
public final class jf2 implements oo6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((skb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (!this.c) {
            ((skb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
            this.c = true;
        }
    }

    @Override
    public final void c(yi8 yi8Var) {
        if (this.c) {
            a(g());
        }
        this.e = yi8Var;
    }

    @Override
    public final yi8 f() {
        return (yi8) this.e;
    }

    @Override
    public final long g() {
        long j;
        long j2 = this.a;
        if (this.c) {
            ((skb) this.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
            yi8 yi8Var = (yi8) this.e;
            if (yi8Var.a == 1.0f) {
                j = egc.T(elapsedRealtime);
            } else {
                j = elapsedRealtime * yi8Var.c;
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
