package defpackage;
public final class mjc implements Runnable {
    public final byte a;
    public final ekc b;

    public mjc(ekc ekcVar, byte b) {
        this.a = b;
        this.b = ekcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ekc ekcVar = this.b;
        switch (b) {
            case 0:
                if (ekcVar.i()) {
                    ekcVar.j();
                    return;
                }
                return;
            default:
                ujc ujcVar = ekcVar.N;
                ujcVar.G1(true);
                sjc sjcVar = ekcVar.y;
                sjcVar.G1(true);
                ekcVar.Q.a(true, true);
                cm.Y3(sjcVar);
                cm.Y3(ujcVar);
                return;
        }
    }
}
