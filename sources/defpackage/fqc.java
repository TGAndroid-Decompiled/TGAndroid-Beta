package defpackage;
public final class fqc implements wd {
    public final byte a;
    public final mqc b;

    public fqc(mqc mqcVar, byte b) {
        this.a = b;
        this.b = mqcVar;
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        mqc mqcVar = this.b;
        switch (b) {
            case 0:
                mqcVar.finishFragment();
                return;
            case 1:
                mqcVar.J0();
                mqcVar.finishFragment();
                return;
            case 2:
                mqcVar.U = "";
                mqcVar.M0(false);
                return;
            case 3:
                mqcVar.p0();
                return;
            default:
                mqcVar.v0();
                return;
        }
    }
}
