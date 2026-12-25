package defpackage;
public final class v5b implements Runnable {
    public final byte a;
    public final x5b b;

    public v5b(x5b x5bVar, byte b) {
        this.a = b;
        this.b = x5bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x5b x5bVar = this.b;
        switch (b) {
            case 0:
                x5bVar.X0 = false;
                if (!x5bVar.a1 && x5bVar.Y0) {
                    x5bVar.y(true);
                    return;
                }
                return;
            case 1:
                x5bVar.X0 = false;
                return;
            case 2:
                x5bVar.a1 = false;
                if (!x5bVar.X0 && x5bVar.Y0) {
                    x5bVar.y(true);
                    return;
                }
                return;
            default:
                x5bVar.a1 = false;
                return;
        }
    }
}
