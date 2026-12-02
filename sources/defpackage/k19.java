package defpackage;

import java.io.IOException;
public final class k19 implements ky9 {
    public final int a;
    public final boolean b;
    public final m19 c;

    public k19(m19 m19Var, int i, boolean z) {
        this.c = m19Var;
        this.a = i;
        this.b = z;
    }

    @Override
    public final int a() {
        if (this.b) {
            return 4;
        }
        return 0;
    }

    @Override
    public final void g() {
        int i = this.a;
        m19 m19Var = this.c;
        m19Var.M[i].C();
        o17 o17Var = m19Var.y;
        int v3 = m19Var.d.v3(m19Var.W);
        IOException iOException = (IOException) o17Var.d;
        if (iOException == null) {
            ne6 ne6Var = (ne6) o17Var.c;
            if (ne6Var != null) {
                if (v3 == Integer.MIN_VALUE) {
                    v3 = ne6Var.a;
                }
                IOException iOException2 = ne6Var.e;
                if (iOException2 != null && ne6Var.f > v3) {
                    throw iOException2;
                }
                return;
            }
            return;
        }
        throw iOException;
    }

    @Override
    public final boolean i() {
        m19 m19Var = this.c;
        if (!m19Var.C() && m19Var.M[this.a].A(m19Var.j0)) {
            return true;
        }
        return false;
    }

    @Override
    public final int m(long j) {
        m19 m19Var = this.c;
        if (m19Var.C()) {
            return 0;
        }
        int i = this.a;
        m19Var.v(i);
        iy9 iy9Var = m19Var.M[i];
        int x = iy9Var.x(j, m19Var.j0);
        iy9Var.L(x);
        if (x == 0) {
            m19Var.x(i);
        }
        return x;
    }

    @Override
    public final int p(em4 em4Var, rb3 rb3Var, int i) {
        m19 m19Var = this.c;
        if (m19Var.C()) {
            return -3;
        }
        int i2 = this.a;
        m19Var.v(i2);
        int F = m19Var.M[i2].F(em4Var, rb3Var, i, m19Var.j0);
        if (F == -3) {
            m19Var.x(i2);
        }
        return F;
    }
}
