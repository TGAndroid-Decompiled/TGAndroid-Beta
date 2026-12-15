package defpackage;
public final class ikb implements Runnable {
    public final byte a;
    public final xlb b;
    public final boolean c;

    public ikb(xlb xlbVar, boolean z, byte b) {
        this.a = b;
        this.b = xlbVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        xlb xlbVar = this.b;
        switch (b) {
            case 0:
                xlbVar.S = null;
                xlbVar.e = false;
                xlbVar.p(z);
                return;
            case 1:
                xlbVar.d(z);
                return;
            default:
                if (!z) {
                    xlbVar.K0.b(false, false);
                    return;
                }
                return;
        }
    }
}
