package defpackage;
public final class dqb implements Runnable {
    public final byte a;
    public final iqb b;

    public dqb(iqb iqbVar, byte b) {
        this.a = b;
        this.b = iqbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iqb iqbVar = this.b;
        switch (b) {
            case 0:
                iqbVar.b();
                return;
            case 1:
                cm.f3(new dqb(iqbVar, (byte) 0));
                return;
            case 2:
                iqbVar.dismiss();
                return;
            default:
                nx9 nx9Var = iqbVar.L;
                if (nx9Var != null) {
                    nx9Var.a(null);
                    iqbVar.L = null;
                }
                iqbVar.dismiss();
                return;
        }
    }
}
