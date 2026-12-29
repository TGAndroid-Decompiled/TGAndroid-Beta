package defpackage;
public final class gxa implements Runnable {
    public final byte a;
    public final ixa b;

    public gxa(ixa ixaVar, byte b) {
        this.a = b;
        this.b = ixaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ixa ixaVar = this.b;
        switch (b) {
            case 0:
                ixaVar.X0 = false;
                if (!ixaVar.a1 && ixaVar.Y0) {
                    ixaVar.y(true);
                    return;
                }
                return;
            case 1:
                ixaVar.X0 = false;
                return;
            case 2:
                ixaVar.a1 = false;
                if (!ixaVar.X0 && ixaVar.Y0) {
                    ixaVar.y(true);
                    return;
                }
                return;
            default:
                ixaVar.a1 = false;
                return;
        }
    }
}
