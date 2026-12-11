package defpackage;
public final class je5 implements Runnable {
    public final byte a;
    public final ke5 b;

    public je5(ke5 ke5Var, byte b) {
        this.a = b;
        this.b = ke5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ke5 ke5Var = this.b;
        switch (b) {
            case 0:
                vb vbVar = ke5Var.b;
                if (vbVar != null) {
                    vbVar.setVisibility(0);
                }
                am.g3(new je5(ke5Var, (byte) 2), 16L);
                return;
            case 1:
                vb vbVar2 = ke5Var.b;
                if (vbVar2 != null) {
                    vbVar2.setVisibility(4);
                    return;
                }
                return;
            default:
                ke5Var.b();
                return;
        }
    }
}
