package defpackage;
public final class j38 implements Runnable {
    public final byte a;
    public final fjb b;

    public j38(fjb fjbVar, byte b) {
        this.a = b;
        this.b = fjbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fjb fjbVar = this.b;
        switch (b) {
            case 0:
                a48 a48Var = fjbVar.O1;
                if (a48Var != null) {
                    a48Var.D0();
                    return;
                }
                return;
            default:
                fjbVar.e2.q1.setVisibility(8);
                return;
        }
    }
}
