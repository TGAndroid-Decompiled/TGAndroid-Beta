package defpackage;
public final class jc implements Runnable {
    public final byte a;
    public final nc b;

    public jc(nc ncVar, byte b) {
        this.a = b;
        this.b = ncVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nc ncVar = this.b;
        switch (b) {
            case 0:
                ncVar.V0();
                return;
            default:
                q04 q04Var = ncVar.f2;
                q04Var.d.requestFocus();
                an.J3(q04Var.d);
                return;
        }
    }
}
