package defpackage;
public final class mta implements hx2, ey2 {
    public final hx2 a;
    public final ux2 b;

    public mta(hx2 hx2Var, ux2 ux2Var) {
        this.a = hx2Var;
        this.b = ux2Var;
    }

    @Override
    public final ey2 getCallerFrame() {
        hx2 hx2Var = this.a;
        if (hx2Var instanceof ey2) {
            return (ey2) hx2Var;
        }
        return null;
    }

    @Override
    public final ux2 getContext() {
        return this.b;
    }

    @Override
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
