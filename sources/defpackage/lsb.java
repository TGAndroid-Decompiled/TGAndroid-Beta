package defpackage;
public final class lsb implements Runnable {
    public final byte a;
    public final qtb b;

    public lsb(qtb qtbVar, byte b) {
        this.a = b;
        this.b = qtbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qtb qtbVar = this.b;
        switch (b) {
            case 0:
                qtbVar.j0(false);
                qtbVar.i2 = null;
                return;
            default:
                qtbVar.T();
                return;
        }
    }
}
