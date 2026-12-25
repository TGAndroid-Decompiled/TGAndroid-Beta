package defpackage;
public final class scc implements Runnable {
    public final byte a;
    public final adc b;

    public scc(adc adcVar, byte b) {
        this.a = b;
        this.b = adcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        adc adcVar = this.b;
        switch (b) {
            case 0:
                adcVar.b(false);
                return;
            case 1:
                adcVar.c();
                return;
            default:
                adcVar.b(false);
                return;
        }
    }
}
