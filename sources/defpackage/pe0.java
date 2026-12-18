package defpackage;

import java.util.List;
public final class pe0 implements pe4 {
    public final byte a;
    public final jd8 b;
    public final b4b c;

    public pe0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new jd8(4);
                this.c = new b4b(-1, -1, "image/webp");
                return;
            default:
                this.b = new jd8(4);
                this.c = new b4b(-1, -1, "image/avif");
                return;
        }
    }

    @Override
    public final pe4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(qe4 qe4Var, w31 w31Var) {
        byte b = this.a;
        b4b b4bVar = this.c;
        switch (b) {
            case 0:
                return b4bVar.b(qe4Var, w31Var);
            default:
                return b4bVar.b(qe4Var, w31Var);
        }
    }

    @Override
    public final boolean c(qe4 qe4Var) {
        byte b = this.a;
        jd8 jd8Var = this.b;
        switch (b) {
            case 0:
                tf3 tf3Var = (tf3) qe4Var;
                tf3Var.a(4, false);
                jd8Var.K(4);
                tf3Var.l(jd8Var.a, 0, 4, false);
                if (jd8Var.C() == 1718909296) {
                    jd8Var.K(4);
                    tf3Var.l(jd8Var.a, 0, 4, false);
                    if (jd8Var.C() == 1635150182) {
                        return true;
                    }
                }
                return false;
            default:
                jd8Var.K(4);
                tf3 tf3Var2 = (tf3) qe4Var;
                tf3Var2.l(jd8Var.a, 0, 4, false);
                if (jd8Var.C() == 1380533830) {
                    tf3Var2.a(4, false);
                    jd8Var.K(4);
                    tf3Var2.l(jd8Var.a, 0, 4, false);
                    if (jd8Var.C() == 1464156752) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        b4b b4bVar = this.c;
        switch (b) {
            case 0:
                b4bVar.d(j, j2);
                return;
            default:
                b4bVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override
    public final void f(re4 re4Var) {
        byte b = this.a;
        b4b b4bVar = this.c;
        switch (b) {
            case 0:
                b4bVar.f(re4Var);
                return;
            default:
                b4bVar.f(re4Var);
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
