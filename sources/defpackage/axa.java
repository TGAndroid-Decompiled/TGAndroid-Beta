package defpackage;
public final class axa implements Runnable {
    public final byte a;
    public final cxa b;

    public axa(cxa cxaVar, byte b) {
        this.a = b;
        this.b = cxaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cxa cxaVar = this.b;
        switch (b) {
            case 0:
                cxaVar.post(new axa(cxaVar, (byte) 1));
                return;
            default:
                cxaVar.f0.N0 = true;
                cxaVar.L.clear();
                cxaVar.M.clear();
                cxaVar.N.clear();
                cxaVar.invalidate();
                return;
        }
    }
}
