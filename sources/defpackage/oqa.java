package defpackage;
public final class oqa implements Runnable {
    public final byte a;
    public final qqa b;

    public oqa(qqa qqaVar, byte b) {
        this.a = b;
        this.b = qqaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qqa qqaVar = this.b;
        switch (b) {
            case 0:
                qqaVar.a1 = false;
                if (!qqaVar.X0 && qqaVar.Y0) {
                    qqaVar.y(true);
                    return;
                }
                return;
            case 1:
                qqaVar.a1 = false;
                return;
            case 2:
                qqaVar.X0 = false;
                if (!qqaVar.a1 && qqaVar.Y0) {
                    qqaVar.y(true);
                    return;
                }
                return;
            default:
                qqaVar.X0 = false;
                return;
        }
    }
}
