package defpackage;
public final class lya implements dz2, a03 {
    public final dz2 a;
    public final qz2 b;

    public lya(dz2 dz2Var, qz2 qz2Var) {
        this.a = dz2Var;
        this.b = qz2Var;
    }

    @Override
    public final a03 getCallerFrame() {
        dz2 dz2Var = this.a;
        if (dz2Var instanceof a03) {
            return (a03) dz2Var;
        }
        return null;
    }

    @Override
    public final qz2 getContext() {
        return this.b;
    }

    @Override
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
