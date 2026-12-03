package defpackage;
public final class hd8 extends fo {
    public final byte b;
    public final kd8 c;

    public hd8(kd8 kd8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = kd8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                return;
            default:
                this.c = kd8Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        byte b = this.b;
        kd8 kd8Var = this.c;
        switch (b) {
            case 0:
                kd8Var.r = f;
                ((kd8) obj).invalidate();
                return;
            default:
                kd8Var.n = f;
                ((kd8) obj).invalidate();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        kd8 kd8Var = this.c;
        switch (b) {
            case 0:
                kd8 kd8Var2 = (kd8) obj;
                return Float.valueOf(kd8Var.r);
            default:
                kd8 kd8Var3 = (kd8) obj;
                return Float.valueOf(kd8Var.n);
        }
    }
}
