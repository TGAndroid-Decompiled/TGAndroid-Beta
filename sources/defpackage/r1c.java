package defpackage;
public final class r1c implements Runnable {
    public final byte a;
    public final z1c b;

    public r1c(z1c z1cVar, byte b) {
        this.a = b;
        this.b = z1cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z1c z1cVar = this.b;
        switch (b) {
            case 0:
                z1cVar.b(false);
                return;
            case 1:
                z1cVar.c();
                return;
            default:
                z1cVar.b(false);
                return;
        }
    }
}
