package defpackage;
public final class ekc implements Runnable {
    public final byte a;
    public final fkc b;

    public ekc(fkc fkcVar, byte b) {
        this.a = b;
        this.b = fkcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fkc fkcVar = this.b;
        switch (b) {
            case 0:
                fkcVar.F = null;
                if (fkcVar.G != -1) {
                    fkcVar.H.getNotificationCenter().j(fkcVar.G);
                    fkcVar.G = -1;
                    return;
                }
                return;
            default:
                fkcVar.F = null;
                if (fkcVar.G != -1) {
                    fkcVar.H.getNotificationCenter().j(fkcVar.G);
                    fkcVar.G = -1;
                    return;
                }
                return;
        }
    }
}
