package defpackage;
public final class qn8 extends to {
    public final byte b;
    public final tn8 c;

    public qn8(tn8 tn8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = tn8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                return;
            default:
                this.c = tn8Var;
                return;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        byte b = this.b;
        tn8 tn8Var = this.c;
        switch (b) {
            case 0:
                tn8Var.r = f;
                ((tn8) obj).invalidate();
                return;
            default:
                tn8Var.n = f;
                ((tn8) obj).invalidate();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        tn8 tn8Var = this.c;
        switch (b) {
            case 0:
                tn8 tn8Var2 = (tn8) obj;
                return Float.valueOf(tn8Var.r);
            default:
                tn8 tn8Var3 = (tn8) obj;
                return Float.valueOf(tn8Var.n);
        }
    }
}
