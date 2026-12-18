package defpackage;
public final class bsb implements Runnable {
    public final byte a;
    public final qtb b;
    public final boolean c;

    public bsb(qtb qtbVar, boolean z, byte b) {
        this.a = b;
        this.b = qtbVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        qtb qtbVar = this.b;
        switch (b) {
            case 0:
                qtbVar.V = null;
                qtbVar.e = false;
                qtbVar.p(z);
                return;
            case 1:
                qtbVar.d(z);
                return;
            default:
                if (!z) {
                    qtbVar.N0.b(false, false);
                    return;
                }
                return;
        }
    }
}
