package defpackage;
public final class vib implements Runnable {
    public final byte a;
    public final bkb b;

    public vib(bkb bkbVar, byte b) {
        this.a = b;
        this.b = bkbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bkb bkbVar = this.b;
        switch (b) {
            case 0:
                bkbVar.j0(false);
                bkbVar.f2 = null;
                return;
            default:
                bkbVar.T();
                return;
        }
    }
}
