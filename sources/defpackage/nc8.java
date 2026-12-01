package defpackage;
public final class nc8 extends qn {
    public final byte b;
    public final qc8 c;

    public nc8(qc8 qc8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = qc8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                return;
            default:
                this.c = qc8Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        byte b = this.b;
        qc8 qc8Var = this.c;
        switch (b) {
            case 0:
                qc8Var.r = f;
                ((qc8) obj).invalidate();
                return;
            default:
                qc8Var.n = f;
                ((qc8) obj).invalidate();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        qc8 qc8Var = this.c;
        switch (b) {
            case 0:
                qc8 qc8Var2 = (qc8) obj;
                return Float.valueOf(qc8Var.r);
            default:
                qc8 qc8Var3 = (qc8) obj;
                return Float.valueOf(qc8Var.n);
        }
    }
}
