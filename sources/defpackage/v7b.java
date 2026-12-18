package defpackage;
public final class v7b implements v03, s13 {
    public final v03 a;
    public final i13 b;

    public v7b(v03 v03Var, i13 i13Var) {
        this.a = v03Var;
        this.b = i13Var;
    }

    @Override
    public final s13 getCallerFrame() {
        v03 v03Var = this.a;
        if (v03Var instanceof s13) {
            return (s13) v03Var;
        }
        return null;
    }

    @Override
    public final i13 getContext() {
        return this.b;
    }

    @Override
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
