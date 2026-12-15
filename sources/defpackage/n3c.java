package defpackage;
public final class n3c implements Runnable {
    public final byte a;
    public final u3c b;

    public n3c(u3c u3cVar, byte b) {
        this.a = b;
        this.b = u3cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u3c u3cVar = this.b;
        switch (b) {
            case 0:
                u3cVar.b(false);
                return;
            case 1:
                u3cVar.c();
                return;
            default:
                u3cVar.b(false);
                return;
        }
    }
}
