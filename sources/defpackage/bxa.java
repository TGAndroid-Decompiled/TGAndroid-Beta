package defpackage;
public final class bxa implements Runnable {
    public final byte a;
    public final dxa b;

    public bxa(dxa dxaVar, byte b) {
        this.a = b;
        this.b = dxaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dxa dxaVar = this.b;
        switch (b) {
            case 0:
                dxaVar.W0 = false;
                if (!dxaVar.Z0 && dxaVar.X0) {
                    dxaVar.y(true);
                    return;
                }
                return;
            case 1:
                dxaVar.W0 = false;
                return;
            case 2:
                dxaVar.Z0 = false;
                if (!dxaVar.W0 && dxaVar.X0) {
                    dxaVar.y(true);
                    return;
                }
                return;
            default:
                dxaVar.Z0 = false;
                return;
        }
    }
}
