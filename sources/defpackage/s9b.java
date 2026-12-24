package defpackage;
public final class s9b implements x13, u23 {
    public final x13 a;
    public final k23 b;

    public s9b(x13 x13Var, k23 k23Var) {
        this.a = x13Var;
        this.b = k23Var;
    }

    @Override
    public final u23 getCallerFrame() {
        x13 x13Var = this.a;
        if (x13Var instanceof u23) {
            return (u23) x13Var;
        }
        return null;
    }

    @Override
    public final k23 getContext() {
        return this.b;
    }

    @Override
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
