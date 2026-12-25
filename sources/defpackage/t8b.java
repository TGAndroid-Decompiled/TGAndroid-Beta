package defpackage;
public final class t8b implements v13, s23 {
    public final v13 a;
    public final i23 b;

    public t8b(v13 v13Var, i23 i23Var) {
        this.a = v13Var;
        this.b = i23Var;
    }

    @Override
    public final s23 getCallerFrame() {
        v13 v13Var = this.a;
        if (v13Var instanceof s23) {
            return (s23) v13Var;
        }
        return null;
    }

    @Override
    public final i23 getContext() {
        return this.b;
    }

    @Override
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
