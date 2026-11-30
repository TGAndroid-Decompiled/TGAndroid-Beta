package defpackage;
public final class tsa implements ix2, fy2 {
    public final ix2 a;
    public final vx2 b;

    public tsa(ix2 ix2Var, vx2 vx2Var) {
        this.a = ix2Var;
        this.b = vx2Var;
    }

    @Override
    public final fy2 getCallerFrame() {
        ix2 ix2Var = this.a;
        if (ix2Var instanceof fy2) {
            return (fy2) ix2Var;
        }
        return null;
    }

    @Override
    public final vx2 getContext() {
        return this.b;
    }

    @Override
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
