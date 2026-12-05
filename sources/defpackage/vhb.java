package defpackage;
public final class vhb implements Runnable {
    public final byte a;
    public final bjb b;

    public vhb(bjb bjbVar, byte b) {
        this.a = b;
        this.b = bjbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bjb bjbVar = this.b;
        switch (b) {
            case 0:
                bjbVar.j0(false);
                bjbVar.f2 = null;
                return;
            default:
                bjbVar.T();
                return;
        }
    }
}
