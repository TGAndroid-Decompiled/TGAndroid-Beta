package defpackage;
public final class ina implements Runnable {
    public final byte a;
    public final kna b;

    public ina(kna knaVar, byte b) {
        this.a = b;
        this.b = knaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kna knaVar = this.b;
        switch (b) {
            case 0:
                knaVar.post(new ina(knaVar, (byte) 1));
                return;
            default:
                knaVar.f0.N0 = true;
                knaVar.L.clear();
                knaVar.M.clear();
                knaVar.N.clear();
                knaVar.invalidate();
                return;
        }
    }
}
