package defpackage;
public final class ii8 extends ep {
    public final byte b;
    public final li8 c;

    public ii8(li8 li8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = li8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                return;
            default:
                this.c = li8Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        byte b = this.b;
        li8 li8Var = this.c;
        switch (b) {
            case 0:
                li8Var.r = f;
                ((li8) obj).invalidate();
                return;
            default:
                li8Var.n = f;
                ((li8) obj).invalidate();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        li8 li8Var = this.c;
        switch (b) {
            case 0:
                li8 li8Var2 = (li8) obj;
                return Float.valueOf(li8Var.r);
            default:
                li8 li8Var3 = (li8) obj;
                return Float.valueOf(li8Var.n);
        }
    }
}
