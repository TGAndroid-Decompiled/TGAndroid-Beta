package defpackage;
public final class pl2 implements Runnable {
    public final byte a;
    public final ql2 b;

    public pl2(ql2 ql2Var, byte b) {
        this.a = b;
        this.b = ql2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ql2 ql2Var = this.b;
        switch (b) {
            case 0:
                za zaVar = ql2Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    return;
                }
                return;
            default:
                za zaVar2 = ql2Var.a;
                if (zaVar2 != null) {
                    zaVar2.j3.O(true);
                    return;
                }
                return;
        }
    }
}
