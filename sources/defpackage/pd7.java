package defpackage;

import android.util.Pair;
import java.io.IOException;
public final class pd7 implements jd7, jy3 {
    public final rd7 a;
    public final sd7 b;

    public pd7(sd7 sd7Var, rd7 rd7Var) {
        this.b = sd7Var;
        this.a = rd7Var;
    }

    @Override
    public final void J(int i, fd7 fd7Var) {
        Pair b = b(i, fd7Var);
        if (b != null) {
            this.b.j.f(new od7(this, b, (byte) 0));
        }
    }

    @Override
    public final void O(int i, fd7 fd7Var, rn6 rn6Var, w67 w67Var, int i2) {
        Pair b = b(i, fd7Var);
        if (b != null) {
            this.b.j.f(new fl7(this, b, rn6Var, w67Var, i2, (byte) 22));
        }
    }

    @Override
    public final void a(int i, fd7 fd7Var, Exception exc) {
        Pair b = b(i, fd7Var);
        if (b != null) {
            this.b.j.f(new yt6(this, b, exc, (byte) 19));
        }
    }

    public final Pair b(int i, fd7 fd7Var) {
        fd7 fd7Var2;
        rd7 rd7Var = this.a;
        fd7 fd7Var3 = null;
        if (fd7Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 < rd7Var.c.size()) {
                    if (((fd7) rd7Var.c.get(i2)).d == fd7Var.d) {
                        Object obj = fd7Var.a;
                        Object obj2 = rd7Var.b;
                        int i3 = sx8.n;
                        fd7Var2 = fd7Var.a(Pair.create(obj2, obj));
                        break;
                    }
                    i2++;
                } else {
                    fd7Var2 = null;
                    break;
                }
            }
            if (fd7Var2 == null) {
                return null;
            }
            fd7Var3 = fd7Var2;
        }
        return Pair.create(Integer.valueOf(i + rd7Var.d), fd7Var3);
    }

    @Override
    public final void i(int i, fd7 fd7Var, w67 w67Var) {
        Pair b = b(i, fd7Var);
        if (b != null) {
            this.b.j.f(new md7(this, b, w67Var, (byte) 1));
        }
    }

    @Override
    public final void k(int i, fd7 fd7Var, w67 w67Var) {
        Pair b = b(i, fd7Var);
        if (b != null) {
            this.b.j.f(new md7(this, b, w67Var, (byte) 0));
        }
    }

    @Override
    public final void m(int i, fd7 fd7Var, o7g o7gVar) {
        Pair b = b(i, fd7Var);
        if (b != null) {
            this.b.j.f(new yt6(this, b, o7gVar, (byte) 18));
        }
    }

    @Override
    public final void o(int i, fd7 fd7Var, int i2) {
        Pair b = b(i, fd7Var);
        if (b != null) {
            this.b.j.f(new jk4(this, b, i2, (byte) 9));
        }
    }

    @Override
    public final void t(int i, fd7 fd7Var, rn6 rn6Var, w67 w67Var) {
        Pair b = b(i, fd7Var);
        if (b != null) {
            this.b.j.f(new nd7(this, b, rn6Var, w67Var, (byte) 0));
        }
    }

    @Override
    public final void v(int i, fd7 fd7Var, rn6 rn6Var, w67 w67Var) {
        Pair b = b(i, fd7Var);
        if (b != null) {
            this.b.j.f(new nd7(this, b, rn6Var, w67Var, (byte) 1));
        }
    }

    @Override
    public final void x(int i, fd7 fd7Var, rn6 rn6Var, w67 w67Var, IOException iOException, boolean z) {
        Pair b = b(i, fd7Var);
        if (b != null) {
            this.b.j.f(new zoa(this, b, rn6Var, w67Var, iOException, z, (byte) 10));
        }
    }

    @Override
    public final void z(int i, fd7 fd7Var) {
        Pair b = b(i, fd7Var);
        if (b != null) {
            this.b.j.f(new od7(this, b, (byte) 1));
        }
    }
}
