package defpackage;
public final class gd8 extends eo {
    public final byte b;
    public final jd8 c;

    public gd8(jd8 jd8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = jd8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                return;
            default:
                this.c = jd8Var;
                return;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        byte b = this.b;
        jd8 jd8Var = this.c;
        switch (b) {
            case 0:
                jd8Var.r = f;
                ((jd8) obj).invalidate();
                return;
            default:
                jd8Var.n = f;
                ((jd8) obj).invalidate();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        jd8 jd8Var = this.c;
        switch (b) {
            case 0:
                jd8 jd8Var2 = (jd8) obj;
                return Float.valueOf(jd8Var.r);
            default:
                jd8 jd8Var3 = (jd8) obj;
                return Float.valueOf(jd8Var.n);
        }
    }
}
