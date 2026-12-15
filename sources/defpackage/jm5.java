package defpackage;

import android.util.Pair;
import java.util.List;
public final class jm5 implements cb4 {
    public final byte a;
    public final fwa b;
    public eb4 c;
    public cb4 d;
    public Pair e;
    public final cb4 f;

    public jm5(int i, byte b) {
        e36 e36Var;
        im5 im5Var;
        this.a = b;
        switch (b) {
            case 1:
                this.b = new fwa(65496, 2, "image/jpeg");
                if ((i & 1) == 0) {
                    e36Var = new e36();
                } else {
                    e36Var = null;
                }
                this.f = e36Var;
                return;
            default:
                this.b = new fwa(-1, -1, "image/heif");
                if ((i & 1) != 0) {
                    im5Var = null;
                } else {
                    im5Var = new im5();
                }
                this.f = im5Var;
                return;
        }
    }

    @Override
    public final cb4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(db4 db4Var, e31 e31Var) {
        byte b = this.a;
        cb4 cb4Var = this.b;
        boolean z = true;
        cb4 cb4Var2 = this.f;
        switch (b) {
            case 0:
                cb4 cb4Var3 = this.d;
                if (cb4Var3 == null) {
                    cb4 cb4Var4 = (im5) cb4Var2;
                    if (cb4Var3 != null) {
                        z = false;
                    }
                    o7f.p(z);
                    cb4Var4.getClass();
                    if (cb4Var4.c(db4Var)) {
                        cb4Var = cb4Var4;
                    }
                    this.d = cb4Var;
                    ((yd3) db4Var).f = 0;
                    Pair pair = this.e;
                    if (pair != null) {
                        cb4Var.d(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    cb4 cb4Var5 = this.d;
                    eb4 eb4Var = this.c;
                    eb4Var.getClass();
                    cb4Var5.f(eb4Var);
                }
                return this.d.b(db4Var, e31Var);
            default:
                cb4 cb4Var6 = this.d;
                if (cb4Var6 == null) {
                    cb4 cb4Var7 = (e36) cb4Var2;
                    if (cb4Var6 != null) {
                        z = false;
                    }
                    o7f.p(z);
                    cb4Var7.getClass();
                    if (cb4Var7.c(db4Var)) {
                        cb4Var = cb4Var7;
                    }
                    this.d = cb4Var;
                    ((yd3) db4Var).f = 0;
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        cb4Var.d(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    cb4 cb4Var8 = this.d;
                    eb4 eb4Var2 = this.c;
                    eb4Var2.getClass();
                    cb4Var8.f(eb4Var2);
                }
                return this.d.b(db4Var, e31Var);
        }
    }

    @Override
    public final boolean c(db4 db4Var) {
        byte b = this.a;
        cb4 cb4Var = this.f;
        switch (b) {
            case 0:
                if (((im5) cb4Var) != null && tze.a((yd3) db4Var, true)) {
                    return true;
                }
                yd3 yd3Var = (yd3) db4Var;
                yd3Var.f = 0;
                return tze.a(yd3Var, false);
            default:
                e36 e36Var = (e36) cb4Var;
                if (e36Var != null && e36Var.c(db4Var)) {
                    return true;
                }
                ((yd3) db4Var).f = 0;
                return this.b.c(db4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                cb4 cb4Var = this.d;
                if (cb4Var != null) {
                    cb4Var.d(j, j2);
                    return;
                } else {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    return;
                }
            default:
                cb4 cb4Var2 = this.d;
                if (cb4Var2 != null) {
                    cb4Var2.d(j, j2);
                    return;
                } else {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    return;
                }
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        zu5 zu5Var = bv5.b;
        return li9.e;
    }

    @Override
    public final void f(eb4 eb4Var) {
        byte b = this.a;
        fwa fwaVar = this.b;
        cb4 cb4Var = this.f;
        switch (b) {
            case 0:
                this.c = eb4Var;
                if (((im5) cb4Var) == null) {
                    this.d = fwaVar;
                    fwaVar.f(eb4Var);
                    return;
                }
                return;
            default:
                this.c = eb4Var;
                if (((e36) cb4Var) == null) {
                    this.d = fwaVar;
                    fwaVar.f(eb4Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
        cb4 cb4Var = this.f;
        switch (b) {
            case 0:
                im5 im5Var = (im5) cb4Var;
                if (im5Var != null) {
                    im5Var.release();
                    return;
                }
                return;
            default:
                e36 e36Var = (e36) cb4Var;
                if (e36Var != null) {
                    e36Var.release();
                    return;
                }
                return;
        }
    }
}
