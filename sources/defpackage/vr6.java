package defpackage;
public final class vr6 implements we {
    public final byte a;
    public final ev6 b;

    public vr6(ev6 ev6Var, byte b) {
        this.a = b;
        this.b = ev6Var;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        ev6 ev6Var = this.b;
        switch (b) {
            case 0:
                ev6Var.b[ev6Var.a].d();
                ev6Var.O1(true, true);
                return;
            default:
                ev6Var.r0 = true;
                if (ev6Var.a != 0) {
                    ev6Var.a2(0, true, null, true);
                    return;
                }
                return;
        }
    }
}
