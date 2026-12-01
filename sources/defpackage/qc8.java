package defpackage;
public final class qc8 extends qn {
    public final byte b;
    public final tc8 c;

    public qc8(tc8 tc8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = tc8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                return;
            default:
                this.c = tc8Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        byte b = this.b;
        tc8 tc8Var = this.c;
        switch (b) {
            case 0:
                tc8Var.r = f;
                ((tc8) obj).invalidate();
                return;
            default:
                tc8Var.n = f;
                ((tc8) obj).invalidate();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        tc8 tc8Var = this.c;
        switch (b) {
            case 0:
                tc8 tc8Var2 = (tc8) obj;
                return Float.valueOf(tc8Var.r);
            default:
                tc8 tc8Var3 = (tc8) obj;
                return Float.valueOf(tc8Var.n);
        }
    }
}
