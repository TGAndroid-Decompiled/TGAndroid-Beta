package defpackage;
public final class ux0 implements qhe {
    public final byte a;
    public final o04 b;

    public ux0(o04 o04Var, byte b) {
        this.a = b;
        this.b = o04Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        o04 o04Var = this.b;
        switch (b) {
            case 0:
                an.x1(o04Var);
                an.i3((Runnable) obj, 80L);
                return;
            default:
                o04Var.I(((Integer) obj).intValue());
                return;
        }
    }
}
