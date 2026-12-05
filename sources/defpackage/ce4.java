package defpackage;
public final class ce4 implements Runnable {
    public final byte a;
    public final je4 b;
    public final ie4 c;

    public ce4(je4 je4Var, ie4 ie4Var, byte b) {
        this.a = b;
        this.b = je4Var;
        this.c = ie4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ie4 ie4Var = this.c;
        je4 je4Var = this.b;
        switch (b) {
            case 0:
                je4Var.k(ie4Var, null);
                ie4Var.f.freeResources();
                return;
            default:
                ie4Var.l = null;
                je4Var.H0.remove(ie4Var);
                ie4Var.k = true;
                return;
        }
    }
}
