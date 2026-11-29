package defpackage;

import android.os.SystemClock;
public final class fg2 implements fo6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((vjb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (!this.c) {
            ((vjb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
            this.c = true;
        }
    }

    @Override
    public final void c(zh8 zh8Var) {
        if (this.c) {
            a(g());
        }
        this.e = zh8Var;
    }

    @Override
    public final zh8 f() {
        return (zh8) this.e;
    }

    @Override
    public final long g() {
        long j;
        long j2 = this.a;
        if (this.c) {
            ((vjb) this.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
            zh8 zh8Var = (zh8) this.e;
            if (zh8Var.a == 1.0f) {
                j = ifc.T(elapsedRealtime);
            } else {
                j = elapsedRealtime * zh8Var.c;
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
