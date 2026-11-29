package defpackage;
public final class mdb implements Runnable {
    public final byte a;
    public final seb b;

    public mdb(seb sebVar, byte b) {
        this.a = b;
        this.b = sebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        seb sebVar = this.b;
        switch (b) {
            case 0:
                sebVar.j0(false);
                sebVar.f2 = null;
                return;
            case 1:
                sebVar.j0(false);
                sebVar.f2 = null;
                return;
            default:
                sebVar.T();
                return;
        }
    }
}
