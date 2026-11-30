package defpackage;
public final class bua implements kx2, hy2 {
    public final kx2 a;
    public final xx2 b;

    public bua(kx2 kx2Var, xx2 xx2Var) {
        this.a = kx2Var;
        this.b = xx2Var;
    }

    @Override
    public final hy2 getCallerFrame() {
        kx2 kx2Var = this.a;
        if (kx2Var instanceof hy2) {
            return (hy2) kx2Var;
        }
        return null;
    }

    @Override
    public final xx2 getContext() {
        return this.b;
    }

    @Override
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
