package defpackage;
public final class ho4 implements Runnable {
    public final byte a;
    public final kvb b;

    public ho4(kvb kvbVar, byte b) {
        this.a = b;
        this.b = kvbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kvb kvbVar = this.b;
        switch (b) {
            case 0:
                rt7.e().k(276, kvbVar, Boolean.TRUE, null, -1);
                return;
            default:
                kvbVar.r();
                return;
        }
    }
}
