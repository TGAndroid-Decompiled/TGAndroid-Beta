package defpackage;
public final class rkb implements Runnable {
    public final byte a;
    public final xlb b;

    public rkb(xlb xlbVar, byte b) {
        this.a = b;
        this.b = xlbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xlb xlbVar = this.b;
        switch (b) {
            case 0:
                xlbVar.j0(false);
                xlbVar.f2 = null;
                return;
            default:
                xlbVar.T();
                return;
        }
    }
}
