package defpackage;
public final class kl5 implements Runnable {
    public final byte a;
    public final ll5 b;

    public kl5(ll5 ll5Var, byte b) {
        this.a = b;
        this.b = ll5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ll5 ll5Var = this.b;
        switch (b) {
            case 0:
                wb wbVar = ll5Var.b;
                if (wbVar != null) {
                    wbVar.setVisibility(0);
                }
                cn.h3(new kl5(ll5Var, (byte) 2), 16L);
                return;
            case 1:
                wb wbVar2 = ll5Var.b;
                if (wbVar2 != null) {
                    wbVar2.setVisibility(4);
                    return;
                }
                return;
            default:
                ll5Var.b();
                return;
        }
    }
}
