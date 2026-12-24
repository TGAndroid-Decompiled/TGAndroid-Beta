package defpackage;
public class nca extends b2 implements u23 {
    public final x13 e;

    public nca(x13 x13Var, k23 k23Var) {
        super(k23Var, true);
        this.e = x13Var;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public void f(Object obj) {
        we8.b(jef.a(this.e), v1f.a(obj));
    }

    @Override
    public void g(Object obj) {
        this.e.resumeWith(v1f.a(obj));
    }

    @Override
    public final u23 getCallerFrame() {
        x13 x13Var = this.e;
        if (x13Var instanceof u23) {
            return (u23) x13Var;
        }
        return null;
    }
}
