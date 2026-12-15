package defpackage;
public final class e94 implements pe6, ew2 {
    public final byte a;
    public final float b;

    public e94(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        fp8 fp8Var = (fp8) obj;
        switch (b) {
            case 1:
                fp8Var.c(f);
                return;
            default:
                fp8Var.R(f);
                return;
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((so8) obj).q(this.b);
    }
}
