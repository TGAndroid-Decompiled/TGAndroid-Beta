package defpackage;
public final class nla implements Runnable {
    public final byte a;
    public final rma b;

    public nla(rma rmaVar, byte b) {
        this.a = b;
        this.b = rmaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rma rmaVar = this.b;
        switch (b) {
            case 0:
                rmaVar.u2 = true;
                iv4 iv4Var = rmaVar.s2;
                iv4Var.r.setText("");
                nm.J3(iv4Var.r);
                return;
            default:
                yt6 yt6Var = new yt6((byte) 22);
                if (rmaVar.d) {
                    iv4 iv4Var2 = rmaVar.s2;
                    if (iv4Var2 != null) {
                        nm.x1(iv4Var2.r);
                    }
                    nm.i3(yt6Var, 300L);
                    return;
                }
                yt6Var.run();
                return;
        }
    }
}
