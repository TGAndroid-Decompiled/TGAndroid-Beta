package defpackage;
public final class agb implements Runnable {
    public final byte a;
    public final ohb b;
    public final boolean c;

    public agb(ohb ohbVar, boolean z, byte b) {
        this.a = b;
        this.b = ohbVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        ohb ohbVar = this.b;
        switch (b) {
            case 0:
                ohbVar.S = null;
                ohbVar.e = false;
                ohbVar.p(z);
                return;
            case 1:
                ohbVar.d(z);
                return;
            default:
                if (!z) {
                    ohbVar.K0.b(false, false);
                    return;
                }
                return;
        }
    }
}
