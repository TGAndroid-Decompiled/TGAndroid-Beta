package defpackage;
public final class bg8 extends ro {
    public final byte b;
    public final eg8 c;

    public bg8(eg8 eg8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = eg8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                return;
            default:
                this.c = eg8Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        byte b = this.b;
        eg8 eg8Var = this.c;
        switch (b) {
            case 0:
                eg8Var.r = f;
                ((eg8) obj).invalidate();
                return;
            default:
                eg8Var.n = f;
                ((eg8) obj).invalidate();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        eg8 eg8Var = this.c;
        switch (b) {
            case 0:
                eg8 eg8Var2 = (eg8) obj;
                return Float.valueOf(eg8Var.r);
            default:
                eg8 eg8Var3 = (eg8) obj;
                return Float.valueOf(eg8Var.n);
        }
    }
}
