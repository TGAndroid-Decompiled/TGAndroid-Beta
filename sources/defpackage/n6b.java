package defpackage;
public final class n6b implements Runnable {
    public final byte a;
    public final p6b b;

    public n6b(p6b p6bVar, byte b) {
        this.a = b;
        this.b = p6bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p6b p6bVar = this.b;
        switch (b) {
            case 0:
                p6bVar.X0 = false;
                if (!p6bVar.a1 && p6bVar.Y0) {
                    p6bVar.y(true);
                    return;
                }
                return;
            case 1:
                p6bVar.X0 = false;
                return;
            case 2:
                p6bVar.a1 = false;
                if (!p6bVar.X0 && p6bVar.Y0) {
                    p6bVar.y(true);
                    return;
                }
                return;
            default:
                p6bVar.a1 = false;
                return;
        }
    }
}
