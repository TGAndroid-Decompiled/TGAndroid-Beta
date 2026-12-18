package defpackage;

import android.util.Pair;
import java.io.IOException;
public final class cc7 implements wb7, bx3 {
    public final ec7 a;
    public final fc7 b;

    public cc7(fc7 fc7Var, ec7 ec7Var) {
        this.b = fc7Var;
        this.a = ec7Var;
    }

    @Override
    public final void J(int i, sb7 sb7Var) {
        Pair b = b(i, sb7Var);
        if (b != null) {
            this.b.j.f(new bc7(this, b, (byte) 0));
        }
    }

    @Override
    public final void O(int i, sb7 sb7Var, im6 im6Var, k57 k57Var, int i2) {
        Pair b = b(i, sb7Var);
        if (b != null) {
            this.b.j.f(new tj7(this, b, im6Var, k57Var, i2, (byte) 22));
        }
    }

    @Override
    public final void a(int i, sb7 sb7Var, Exception exc) {
        Pair b = b(i, sb7Var);
        if (b != null) {
            this.b.j.f(new qs6(this, b, exc, (byte) 16));
        }
    }

    public final Pair b(int i, sb7 sb7Var) {
        sb7 sb7Var2;
        ec7 ec7Var = this.a;
        sb7 sb7Var3 = null;
        if (sb7Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 < ec7Var.c.size()) {
                    if (((sb7) ec7Var.c.get(i2)).d == sb7Var.d) {
                        Object obj = sb7Var.a;
                        Object obj2 = ec7Var.b;
                        int i3 = fw8.n;
                        sb7Var2 = sb7Var.a(Pair.create(obj2, obj));
                        break;
                    }
                    i2++;
                } else {
                    sb7Var2 = null;
                    break;
                }
            }
            if (sb7Var2 == null) {
                return null;
            }
            sb7Var3 = sb7Var2;
        }
        return Pair.create(Integer.valueOf(i + ec7Var.d), sb7Var3);
    }

    @Override
    public final void i(int i, sb7 sb7Var, k57 k57Var) {
        Pair b = b(i, sb7Var);
        if (b != null) {
            this.b.j.f(new zb7(this, b, k57Var, (byte) 1));
        }
    }

    @Override
    public final void k(int i, sb7 sb7Var, k57 k57Var) {
        Pair b = b(i, sb7Var);
        if (b != null) {
            this.b.j.f(new zb7(this, b, k57Var, (byte) 0));
        }
    }

    @Override
    public final void m(int i, sb7 sb7Var, c5g c5gVar) {
        Pair b = b(i, sb7Var);
        if (b != null) {
            this.b.j.f(new qs6(this, b, c5gVar, (byte) 15));
        }
    }

    @Override
    public final void o(int i, sb7 sb7Var, int i2) {
        Pair b = b(i, sb7Var);
        if (b != null) {
            this.b.j.f(new fj4(this, b, i2, (byte) 9));
        }
    }

    @Override
    public final void t(int i, sb7 sb7Var, im6 im6Var, k57 k57Var) {
        Pair b = b(i, sb7Var);
        if (b != null) {
            this.b.j.f(new ac7(this, b, im6Var, k57Var, (byte) 0));
        }
    }

    @Override
    public final void v(int i, sb7 sb7Var, im6 im6Var, k57 k57Var) {
        Pair b = b(i, sb7Var);
        if (b != null) {
            this.b.j.f(new ac7(this, b, im6Var, k57Var, (byte) 1));
        }
    }

    @Override
    public final void x(int i, sb7 sb7Var, im6 im6Var, k57 k57Var, IOException iOException, boolean z) {
        Pair b = b(i, sb7Var);
        if (b != null) {
            this.b.j.f(new una(this, b, im6Var, k57Var, iOException, z, (byte) 10));
        }
    }

    @Override
    public final void z(int i, sb7 sb7Var) {
        Pair b = b(i, sb7Var);
        if (b != null) {
            this.b.j.f(new bc7(this, b, (byte) 1));
        }
    }
}
