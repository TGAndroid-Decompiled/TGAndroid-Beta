package defpackage;
public final class qa8 extends so {
    public final byte b;
    public final ta8 c;

    public qa8(ta8 ta8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = ta8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                return;
            default:
                this.c = ta8Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        byte b = this.b;
        ta8 ta8Var = this.c;
        switch (b) {
            case 0:
                ta8Var.r = f;
                ((ta8) obj).invalidate();
                return;
            default:
                ta8Var.n = f;
                ((ta8) obj).invalidate();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        ta8 ta8Var = this.c;
        switch (b) {
            case 0:
                ta8 ta8Var2 = (ta8) obj;
                return Float.valueOf(ta8Var.r);
            default:
                ta8 ta8Var3 = (ta8) obj;
                return Float.valueOf(ta8Var.n);
        }
    }
}
