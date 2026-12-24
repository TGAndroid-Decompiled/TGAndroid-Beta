package defpackage;
public final class esb implements Runnable {
    public final byte a;
    public final ksb b;

    public esb(ksb ksbVar, byte b) {
        this.a = b;
        this.b = ksbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ksb ksbVar = this.b;
        switch (b) {
            case 0:
                ksbVar.b();
                return;
            case 1:
                cn.g3(new esb(ksbVar, (byte) 0));
                return;
            case 2:
                ksbVar.dismiss();
                return;
            default:
                fz9 fz9Var = ksbVar.L;
                if (fz9Var != null) {
                    fz9Var.a(null);
                    ksbVar.L = null;
                }
                ksbVar.dismiss();
                return;
        }
    }
}
