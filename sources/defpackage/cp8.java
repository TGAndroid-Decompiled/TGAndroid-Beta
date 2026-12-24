package defpackage;
public final class cp8 extends tp {
    public final byte b;
    public final fp8 c;

    public cp8(fp8 fp8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = fp8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                return;
            default:
                this.c = fp8Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        byte b = this.b;
        fp8 fp8Var = this.c;
        switch (b) {
            case 0:
                fp8Var.r = f;
                ((fp8) obj).invalidate();
                return;
            default:
                fp8Var.n = f;
                ((fp8) obj).invalidate();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        fp8 fp8Var = this.c;
        switch (b) {
            case 0:
                fp8 fp8Var2 = (fp8) obj;
                return Float.valueOf(fp8Var.r);
            default:
                fp8 fp8Var3 = (fp8) obj;
                return Float.valueOf(fp8Var.n);
        }
    }
}
