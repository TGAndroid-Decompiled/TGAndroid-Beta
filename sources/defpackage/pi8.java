package defpackage;
public final class pi8 extends so {
    public final byte b;
    public final si8 c;

    public pi8(si8 si8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = si8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                return;
            default:
                this.c = si8Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        byte b = this.b;
        si8 si8Var = this.c;
        switch (b) {
            case 0:
                si8Var.r = f;
                ((si8) obj).invalidate();
                return;
            default:
                si8Var.n = f;
                ((si8) obj).invalidate();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        si8 si8Var = this.c;
        switch (b) {
            case 0:
                si8 si8Var2 = (si8) obj;
                return Float.valueOf(si8Var.r);
            default:
                si8 si8Var3 = (si8) obj;
                return Float.valueOf(si8Var.n);
        }
    }
}
