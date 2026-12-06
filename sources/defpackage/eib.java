package defpackage;
public final class eib implements Runnable {
    public final byte a;
    public final kjb b;

    public eib(kjb kjbVar, byte b) {
        this.a = b;
        this.b = kjbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kjb kjbVar = this.b;
        switch (b) {
            case 0:
                kjbVar.j0(false);
                kjbVar.f2 = null;
                return;
            case 1:
                kjbVar.j0(false);
                kjbVar.f2 = null;
                return;
            default:
                kjbVar.T();
                return;
        }
    }
}
