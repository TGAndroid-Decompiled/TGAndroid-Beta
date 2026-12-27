package defpackage;
public final class sxa implements Runnable {
    public final byte a;
    public final uxa b;

    public sxa(uxa uxaVar, byte b) {
        this.a = b;
        this.b = uxaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uxa uxaVar = this.b;
        switch (b) {
            case 0:
                uxaVar.post(new sxa(uxaVar, (byte) 1));
                return;
            default:
                uxaVar.f0.N0 = true;
                uxaVar.L.clear();
                uxaVar.M.clear();
                uxaVar.N.clear();
                uxaVar.invalidate();
                return;
        }
    }
}
