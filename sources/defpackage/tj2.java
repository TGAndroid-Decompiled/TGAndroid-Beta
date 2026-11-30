package defpackage;
public final class tj2 implements rw9 {
    public final rw9 a;
    public final boolean b;
    public boolean c;
    public final uj2 d;

    public tj2(uj2 uj2Var, rw9 rw9Var, boolean z) {
        this.d = uj2Var;
        this.a = rw9Var;
        this.b = z;
    }

    @Override
    public final int a() {
        int a = this.a.a();
        if (this.d.r != Long.MIN_VALUE) {
            a |= 1;
        }
        if (this.b) {
            return (a & (-3)) | 4;
        }
        return a;
    }

    @Override
    public final void g() {
        this.a.g();
    }

    @Override
    public final int h(ao4 ao4Var, ea3 ea3Var, int i) {
        uj2 uj2Var = this.d;
        if (uj2Var.b()) {
            return -3;
        }
        if (this.c) {
            ea3Var.setFlags(4);
            return -4;
        }
        long s = uj2Var.s();
        int h = this.a.h(ao4Var, ea3Var, i);
        if (uj2Var.h != -9223372036854775807L && h != -3) {
            uj2Var.h = -9223372036854775807L;
        }
        if (h == -5) {
            long j = uj2Var.n;
            long j2 = uj2Var.r;
            np4 np4Var = (np4) ao4Var.c;
            np4Var.getClass();
            int i2 = np4Var.S;
            int i3 = np4Var.R;
            if (i3 != 0 || i2 != 0) {
                if (j != 0) {
                    i3 = 0;
                }
                if (j2 != Long.MIN_VALUE) {
                    i2 = 0;
                }
                mp4 a = np4Var.a();
                a.Q = i3;
                a.R = i2;
                ao4Var.c = new np4(a);
            }
            return -5;
        }
        long j3 = uj2Var.r;
        if (j3 != Long.MIN_VALUE && ((h == -4 && ea3Var.e >= j3) || (h == -3 && s == Long.MIN_VALUE && !ea3Var.d))) {
            ea3Var.clear();
            ea3Var.setFlags(4);
            this.c = true;
            return -4;
        }
        return h;
    }

    @Override
    public final boolean j() {
        if (!this.d.b() && this.a.j()) {
            return true;
        }
        return false;
    }

    @Override
    public final int n(long j) {
        if (this.d.b()) {
            return -3;
        }
        return this.a.n(j);
    }
}
