package defpackage;
public final class bya implements Runnable {
    public final byte a;
    public final dya b;

    public bya(dya dyaVar, byte b) {
        this.a = b;
        this.b = dyaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dya dyaVar = this.b;
        switch (b) {
            case 0:
                dyaVar.post(new bya(dyaVar, (byte) 1));
                return;
            default:
                dyaVar.f0.N0 = true;
                dyaVar.L.clear();
                dyaVar.M.clear();
                dyaVar.N.clear();
                dyaVar.invalidate();
                return;
        }
    }
}
