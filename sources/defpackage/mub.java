package defpackage;
public final class mub implements Runnable {
    public final byte a;
    public final svb b;

    public mub(svb svbVar, byte b) {
        this.a = b;
        this.b = svbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        svb svbVar = this.b;
        switch (b) {
            case 0:
                svbVar.j0(false);
                svbVar.i2 = null;
                return;
            case 1:
                svbVar.j0(false);
                svbVar.i2 = null;
                return;
            default:
                svbVar.T();
                return;
        }
    }
}
