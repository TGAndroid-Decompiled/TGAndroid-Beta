package defpackage;
public final class dd5 implements Runnable {
    public final byte a;
    public final ed5 b;

    public dd5(ed5 ed5Var, byte b) {
        this.a = b;
        this.b = ed5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ed5 ed5Var = this.b;
        switch (b) {
            case 0:
                wb wbVar = ed5Var.b;
                if (wbVar != null) {
                    wbVar.setVisibility(0);
                }
                pm.i3(new dd5(ed5Var, (byte) 2), 16L);
                return;
            case 1:
                wb wbVar2 = ed5Var.b;
                if (wbVar2 != null) {
                    wbVar2.setVisibility(4);
                    return;
                }
                return;
            default:
                ed5Var.b();
                return;
        }
    }
}
