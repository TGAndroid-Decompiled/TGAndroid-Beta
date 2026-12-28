package defpackage;
public final class pg8 extends ep {
    public final byte b;
    public final sg8 c;

    public pg8(sg8 sg8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = sg8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                return;
            default:
                this.c = sg8Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        byte b = this.b;
        sg8 sg8Var = this.c;
        switch (b) {
            case 0:
                sg8Var.r = f;
                ((sg8) obj).invalidate();
                return;
            default:
                sg8Var.n = f;
                ((sg8) obj).invalidate();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        sg8 sg8Var = this.c;
        switch (b) {
            case 0:
                sg8 sg8Var2 = (sg8) obj;
                return Float.valueOf(sg8Var.r);
            default:
                sg8 sg8Var3 = (sg8) obj;
                return Float.valueOf(sg8Var.n);
        }
    }
}
