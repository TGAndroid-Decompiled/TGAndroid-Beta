package defpackage;
public final class ah8 extends so {
    public final byte b;
    public final dh8 c;

    public ah8(dh8 dh8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = dh8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                return;
            default:
                this.c = dh8Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        byte b = this.b;
        dh8 dh8Var = this.c;
        switch (b) {
            case 0:
                dh8Var.r = f;
                ((dh8) obj).invalidate();
                return;
            default:
                dh8Var.n = f;
                ((dh8) obj).invalidate();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        dh8 dh8Var = this.c;
        switch (b) {
            case 0:
                dh8 dh8Var2 = (dh8) obj;
                return Float.valueOf(dh8Var.r);
            default:
                dh8 dh8Var3 = (dh8) obj;
                return Float.valueOf(dh8Var.n);
        }
    }
}
