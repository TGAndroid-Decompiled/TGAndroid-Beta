package defpackage;
public final class d3c implements Runnable {
    public final byte a;
    public final l3c b;

    public d3c(l3c l3cVar, byte b) {
        this.a = b;
        this.b = l3cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l3c l3cVar = this.b;
        switch (b) {
            case 0:
                l3cVar.b(false);
                return;
            case 1:
                l3cVar.c();
                return;
            default:
                l3cVar.b(false);
                return;
        }
    }
}
