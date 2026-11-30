package defpackage;
public final class bz5 implements yt2 {
    public final byte a;
    public final he8 b;

    public bz5(he8 he8Var, byte b) {
        this.a = b;
        this.b = he8Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        he8 he8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                he8Var.m0(num);
                return;
            default:
                he8Var.l0(num);
                return;
        }
    }
}
