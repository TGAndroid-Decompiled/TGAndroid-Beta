package defpackage;
public final class jya implements uy2, rz2 {
    public final uy2 a;
    public final hz2 b;

    public jya(uy2 uy2Var, hz2 hz2Var) {
        this.a = uy2Var;
        this.b = hz2Var;
    }

    @Override
    public final rz2 getCallerFrame() {
        uy2 uy2Var = this.a;
        if (uy2Var instanceof rz2) {
            return (rz2) uy2Var;
        }
        return null;
    }

    @Override
    public final hz2 getContext() {
        return this.b;
    }

    @Override
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
