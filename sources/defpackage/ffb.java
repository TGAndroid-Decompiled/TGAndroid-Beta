package defpackage;
public final class ffb implements Runnable {
    public final byte a;
    public final ugb b;
    public final boolean c;

    public ffb(ugb ugbVar, boolean z, byte b) {
        this.a = b;
        this.b = ugbVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        ugb ugbVar = this.b;
        switch (b) {
            case 0:
                ugbVar.S = null;
                ugbVar.e = false;
                ugbVar.p(z);
                return;
            case 1:
                ugbVar.d(z);
                return;
            default:
                if (!z) {
                    ugbVar.K0.b(false, false);
                    return;
                }
                return;
        }
    }
}
