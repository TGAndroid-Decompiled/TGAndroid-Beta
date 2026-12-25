package defpackage;
public class nba extends b2 implements s23 {
    public final v13 e;

    public nba(v13 v13Var, i23 i23Var) {
        super(i23Var, true);
        this.e = v13Var;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public void f(Object obj) {
        nrc.c(fdf.a(this.e), s0f.a(obj));
    }

    @Override
    public void g(Object obj) {
        this.e.resumeWith(s0f.a(obj));
    }

    @Override
    public final s23 getCallerFrame() {
        v13 v13Var = this.e;
        if (v13Var instanceof s23) {
            return (s23) v13Var;
        }
        return null;
    }
}
