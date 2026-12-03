package defpackage;
public final class ay0 implements Runnable {
    public final byte a;
    public final kra b;

    public ay0(kra kraVar, byte b) {
        this.a = b;
        this.b = kraVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kra kraVar = this.b;
        switch (b) {
            case 0:
                kraVar.a(true);
                return;
            case 1:
                kraVar.a(true);
                return;
            case 2:
                if (!kraVar.I && kraVar.W) {
                    kraVar.c();
                    return;
                }
                return;
            default:
                kraVar.a(true);
                return;
        }
    }
}
