package defpackage;
public final class co8 extends tp {
    public final byte b;
    public final fo8 c;

    public co8(fo8 fo8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = fo8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                return;
            default:
                this.c = fo8Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        byte b = this.b;
        fo8 fo8Var = this.c;
        switch (b) {
            case 0:
                fo8Var.r = f;
                ((fo8) obj).invalidate();
                return;
            default:
                fo8Var.n = f;
                ((fo8) obj).invalidate();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        fo8 fo8Var = this.c;
        switch (b) {
            case 0:
                fo8 fo8Var2 = (fo8) obj;
                return Float.valueOf(fo8Var.r);
            default:
                fo8 fo8Var3 = (fo8) obj;
                return Float.valueOf(fo8Var.n);
        }
    }
}
