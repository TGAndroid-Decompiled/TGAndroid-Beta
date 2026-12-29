package defpackage;
public final class jna implements Runnable {
    public final byte a;
    public final noa b;

    public jna(noa noaVar, byte b) {
        this.a = b;
        this.b = noaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        noa noaVar = this.b;
        switch (b) {
            case 0:
                noaVar.u2 = true;
                jv4 jv4Var = noaVar.s2;
                jv4Var.r.setText("");
                nm.J3(jv4Var.r);
                return;
            default:
                ln6 ln6Var = new ln6((byte) 26);
                if (noaVar.d) {
                    jv4 jv4Var2 = noaVar.s2;
                    if (jv4Var2 != null) {
                        nm.x1(jv4Var2.r);
                    }
                    nm.i3(ln6Var, 300L);
                    return;
                }
                ln6Var.run();
                return;
        }
    }
}
