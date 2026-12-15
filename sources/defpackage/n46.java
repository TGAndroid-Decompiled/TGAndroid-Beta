package defpackage;
public final class n46 implements fw2 {
    public final byte a;
    public final zk8 b;

    public n46(zk8 zk8Var, byte b) {
        this.a = b;
        this.b = zk8Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        zk8 zk8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                zk8Var.g0(num);
                return;
            default:
                zk8Var.f0(num);
                return;
        }
    }
}
