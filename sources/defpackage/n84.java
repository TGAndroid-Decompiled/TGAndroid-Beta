package defpackage;
public final class n84 implements pc6, ov2 {
    public final byte a;
    public final float b;

    public n84(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        in8 in8Var = (in8) obj;
        switch (b) {
            case 1:
                in8Var.d(f);
                return;
            default:
                in8Var.R(f);
                return;
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((vm8) obj).q(this.b);
    }
}
