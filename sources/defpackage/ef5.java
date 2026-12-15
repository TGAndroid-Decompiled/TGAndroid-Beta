package defpackage;
public final class ef5 implements Runnable {
    public final byte a;
    public final ff5 b;

    public ef5(ff5 ff5Var, byte b) {
        this.a = b;
        this.b = ff5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ff5 ff5Var = this.b;
        switch (b) {
            case 0:
                wb wbVar = ff5Var.b;
                if (wbVar != null) {
                    wbVar.setVisibility(0);
                }
                bm.g3(new ef5(ff5Var, (byte) 2), 16L);
                return;
            case 1:
                wb wbVar2 = ff5Var.b;
                if (wbVar2 != null) {
                    wbVar2.setVisibility(4);
                    return;
                }
                return;
            default:
                ff5Var.b();
                return;
        }
    }
}
