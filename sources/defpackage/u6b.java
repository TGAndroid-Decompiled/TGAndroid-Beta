package defpackage;
public final class u6b implements Runnable {
    public final byte a;
    public final w6b b;

    public u6b(w6b w6bVar, byte b) {
        this.a = b;
        this.b = w6bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w6b w6bVar = this.b;
        switch (b) {
            case 0:
                w6bVar.X0 = false;
                if (!w6bVar.a1 && w6bVar.Y0) {
                    w6bVar.y(true);
                    return;
                }
                return;
            case 1:
                w6bVar.X0 = false;
                return;
            case 2:
                w6bVar.a1 = false;
                if (!w6bVar.X0 && w6bVar.Y0) {
                    w6bVar.y(true);
                    return;
                }
                return;
            default:
                w6bVar.a1 = false;
                return;
        }
    }
}
