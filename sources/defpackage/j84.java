package defpackage;
public final class j84 implements yb6, kv2 {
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
        tl8 tl8Var = (tl8) obj;
        switch (b) {
            case 1:
                tl8Var.e(f);
                return;
            default:
                tl8Var.R(f);
                return;
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((gl8) obj).q(this.b);
    }
}
