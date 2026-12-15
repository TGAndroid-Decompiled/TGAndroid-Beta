package defpackage;
public final class ug8 extends so {
    public final byte b;
    public final xg8 c;

    public ug8(xg8 xg8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = xg8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                return;
            default:
                this.c = xg8Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        byte b = this.b;
        xg8 xg8Var = this.c;
        switch (b) {
            case 0:
                xg8Var.r = f;
                ((xg8) obj).invalidate();
                return;
            default:
                xg8Var.n = f;
                ((xg8) obj).invalidate();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        xg8 xg8Var = this.c;
        switch (b) {
            case 0:
                xg8 xg8Var2 = (xg8) obj;
                return Float.valueOf(xg8Var.r);
            default:
                xg8 xg8Var3 = (xg8) obj;
                return Float.valueOf(xg8Var.n);
        }
    }
}
