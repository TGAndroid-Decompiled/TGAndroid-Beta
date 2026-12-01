package defpackage;
public final class rc8 extends qn {
    public final byte b;
    public final uc8 c;

    public rc8(uc8 uc8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = uc8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                return;
            default:
                this.c = uc8Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        byte b = this.b;
        uc8 uc8Var = this.c;
        switch (b) {
            case 0:
                uc8Var.r = f;
                ((uc8) obj).invalidate();
                return;
            default:
                uc8Var.n = f;
                ((uc8) obj).invalidate();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        uc8 uc8Var = this.c;
        switch (b) {
            case 0:
                uc8 uc8Var2 = (uc8) obj;
                return Float.valueOf(uc8Var.r);
            default:
                uc8 uc8Var3 = (uc8) obj;
                return Float.valueOf(uc8Var.n);
        }
    }
}
