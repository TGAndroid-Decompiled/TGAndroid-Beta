package defpackage;
public final class j84 implements zb6, kv2 {
    public final byte a;
    public final float b;

    public j84(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        ul8 ul8Var = (ul8) obj;
        switch (b) {
            case 1:
                ul8Var.e(f);
                return;
            default:
                ul8Var.R(f);
                return;
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((hl8) obj).q(this.b);
    }
}
