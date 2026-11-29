package defpackage;
public final class cta implements fy2, cz2 {
    public final fy2 a;
    public final sy2 b;

    public cta(fy2 fy2Var, sy2 sy2Var) {
        this.a = fy2Var;
        this.b = sy2Var;
    }

    @Override
    public final cz2 getCallerFrame() {
        fy2 fy2Var = this.a;
        if (fy2Var instanceof cz2) {
            return (cz2) fy2Var;
        }
        return null;
    }

    @Override
    public final sy2 getContext() {
        return this.b;
    }

    @Override
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
