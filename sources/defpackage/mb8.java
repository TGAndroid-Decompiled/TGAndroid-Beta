package defpackage;
public final class mb8 extends rn {
    public final byte b;
    public final pb8 c;

    public mb8(pb8 pb8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = pb8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                return;
            default:
                this.c = pb8Var;
                return;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        byte b = this.b;
        pb8 pb8Var = this.c;
        switch (b) {
            case 0:
                pb8Var.r = f;
                ((pb8) obj).invalidate();
                return;
            default:
                pb8Var.n = f;
                ((pb8) obj).invalidate();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        pb8 pb8Var = this.c;
        switch (b) {
            case 0:
                pb8 pb8Var2 = (pb8) obj;
                return Float.valueOf(pb8Var.r);
            default:
                pb8 pb8Var3 = (pb8) obj;
                return Float.valueOf(pb8Var.n);
        }
    }
}
