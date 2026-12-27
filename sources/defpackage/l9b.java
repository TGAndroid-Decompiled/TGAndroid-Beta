package defpackage;
public final class l9b implements p13, m23 {
    public final p13 a;
    public final c23 b;

    public l9b(p13 p13Var, c23 c23Var) {
        this.a = p13Var;
        this.b = c23Var;
    }

    @Override
    public final m23 getCallerFrame() {
        p13 p13Var = this.a;
        if (p13Var instanceof m23) {
            return (m23) p13Var;
        }
        return null;
    }

    @Override
    public final c23 getContext() {
        return this.b;
    }

    @Override
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
