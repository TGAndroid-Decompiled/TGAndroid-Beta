package defpackage;
public final class pe8 extends fo {
    public final byte b;
    public final se8 c;

    public pe8(se8 se8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = se8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                return;
            default:
                this.c = se8Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        byte b = this.b;
        se8 se8Var = this.c;
        switch (b) {
            case 0:
                se8Var.r = f;
                ((se8) obj).invalidate();
                return;
            default:
                se8Var.n = f;
                ((se8) obj).invalidate();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        se8 se8Var = this.c;
        switch (b) {
            case 0:
                se8 se8Var2 = (se8) obj;
                return Float.valueOf(se8Var.r);
            default:
                se8 se8Var3 = (se8) obj;
                return Float.valueOf(se8Var.n);
        }
    }
}
