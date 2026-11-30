package defpackage;
public final class pf6 implements ed {
    public final byte a;
    public final vi6 b;

    public pf6(vi6 vi6Var, byte b) {
        this.a = b;
        this.b = vi6Var;
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        vi6 vi6Var = this.b;
        switch (b) {
            case 0:
                vi6Var.b[vi6Var.a].d();
                vi6Var.x1(true, true);
                return;
            default:
                vi6Var.m0 = true;
                if (vi6Var.a != 0) {
                    vi6Var.I1(0, true, null, true);
                    return;
                }
                return;
        }
    }
}
