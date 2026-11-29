package defpackage;
public final class ji6 implements fe {
    public final byte a;
    public final vi6 b;

    public ji6(vi6 vi6Var, byte b) {
        this.a = b;
        this.b = vi6Var;
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        vi6 vi6Var = this.b;
        switch (b) {
            case 0:
                vi6Var.c(true);
                vi6Var.v0.J1(0, true, null, true);
                return;
            default:
                vi6Var.v0.J1(0, true, null, true);
                return;
        }
    }
}
