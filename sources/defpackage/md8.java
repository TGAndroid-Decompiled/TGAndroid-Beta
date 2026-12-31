package defpackage;
public final class md8 extends gp {
    public final byte b;
    public final pd8 c;

    public md8(pd8 pd8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = pd8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                return;
            default:
                this.c = pd8Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        byte b = this.b;
        pd8 pd8Var = this.c;
        switch (b) {
            case 0:
                pd8Var.r = f;
                ((pd8) obj).invalidate();
                return;
            default:
                pd8Var.n = f;
                ((pd8) obj).invalidate();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        pd8 pd8Var = this.c;
        switch (b) {
            case 0:
                pd8 pd8Var2 = (pd8) obj;
                return Float.valueOf(pd8Var.r);
            default:
                pd8 pd8Var3 = (pd8) obj;
                return Float.valueOf(pd8Var.n);
        }
    }
}
