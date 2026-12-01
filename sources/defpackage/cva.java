package defpackage;
public final class cva implements dy2, az2 {
    public final dy2 a;
    public final qy2 b;

    public cva(dy2 dy2Var, qy2 qy2Var) {
        this.a = dy2Var;
        this.b = qy2Var;
    }

    @Override
    public final az2 getCallerFrame() {
        dy2 dy2Var = this.a;
        if (dy2Var instanceof az2) {
            return (az2) dy2Var;
        }
        return null;
    }

    @Override
    public final qy2 getContext() {
        return this.b;
    }

    @Override
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
