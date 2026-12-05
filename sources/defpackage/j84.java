package defpackage;
public final class j84 implements kc6, kv2 {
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
        bn8 bn8Var = (bn8) obj;
        switch (b) {
            case 1:
                bn8Var.e(f);
                return;
            default:
                bn8Var.R(f);
                return;
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((om8) obj).q(this.b);
    }
}
