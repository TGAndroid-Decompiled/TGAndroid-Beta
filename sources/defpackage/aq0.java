package defpackage;
public final class aq0 implements ubf {
    public final byte a;
    public final hq0 b;

    public aq0(hq0 hq0Var, byte b) {
        this.a = b;
        this.b = hq0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        hq0 hq0Var = this.b;
        switch (b) {
            case 0:
                hq0Var.Y = (ki1) obj;
                return;
            default:
                nm.h3(new j20(hq0Var, (ujd) obj, (byte) 17));
                return;
        }
    }
}
