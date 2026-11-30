package defpackage;
public final class fa8 extends qn {
    public final byte b;
    public final ia8 c;

    public fa8(ia8 ia8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = ia8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                return;
            default:
                this.c = ia8Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        byte b = this.b;
        ia8 ia8Var = this.c;
        switch (b) {
            case 0:
                ia8Var.r = f;
                ((ia8) obj).invalidate();
                return;
            default:
                ia8Var.n = f;
                ((ia8) obj).invalidate();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        ia8 ia8Var = this.c;
        switch (b) {
            case 0:
                ia8 ia8Var2 = (ia8) obj;
                return Float.valueOf(ia8Var.r);
            default:
                ia8 ia8Var3 = (ia8) obj;
                return Float.valueOf(ia8Var.n);
        }
    }
}
