package defpackage;
public final class rub implements Runnable {
    public final byte a;
    public final avb b;

    public rub(avb avbVar, byte b) {
        this.a = b;
        this.b = avbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        avb avbVar = this.b;
        switch (b) {
            case 0:
                yub yubVar = avbVar.N;
                if (yubVar != null) {
                    long j = yubVar.a;
                    if (j > 0) {
                        avbVar.I = j;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                uub uubVar = avbVar.a;
                if (uubVar != null) {
                    uubVar.S1();
                    return;
                }
                return;
            default:
                uub uubVar2 = avbVar.a;
                if (uubVar2 != null) {
                    uubVar2.V();
                    return;
                }
                return;
        }
    }
}
