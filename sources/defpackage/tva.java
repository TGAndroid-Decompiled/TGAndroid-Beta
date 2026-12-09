package defpackage;
public final class tva implements Runnable {
    public final byte a;
    public final vva b;

    public tva(vva vvaVar, byte b) {
        this.a = b;
        this.b = vvaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vva vvaVar = this.b;
        switch (b) {
            case 0:
                vvaVar.W0 = false;
                if (!vvaVar.Z0 && vvaVar.X0) {
                    vvaVar.y(true);
                    return;
                }
                return;
            case 1:
                vvaVar.W0 = false;
                return;
            case 2:
                vvaVar.Z0 = false;
                if (!vvaVar.W0 && vvaVar.X0) {
                    vvaVar.y(true);
                    return;
                }
                return;
            default:
                vvaVar.Z0 = false;
                return;
        }
    }
}
