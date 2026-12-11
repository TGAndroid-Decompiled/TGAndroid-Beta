package defpackage;
public final class l1c implements Runnable {
    public final byte a;
    public final t1c b;

    public l1c(t1c t1cVar, byte b) {
        this.a = b;
        this.b = t1cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t1c t1cVar = this.b;
        switch (b) {
            case 0:
                t1cVar.b(false);
                return;
            case 1:
                t1cVar.c();
                return;
            default:
                t1cVar.b(false);
                return;
        }
    }
}
