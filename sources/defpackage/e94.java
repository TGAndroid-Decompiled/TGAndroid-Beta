package defpackage;
public final class e94 implements gf6, cw2 {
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
        br8 br8Var = (br8) obj;
        switch (b) {
            case 1:
                br8Var.e(f);
                return;
            default:
                br8Var.R(f);
                return;
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((oq8) obj).q(this.b);
    }
}
