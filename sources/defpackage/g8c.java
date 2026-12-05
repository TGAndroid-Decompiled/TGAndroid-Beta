package defpackage;
public final class g8c implements Runnable {
    public final byte a;
    public final x8c b;

    public g8c(x8c x8cVar, byte b) {
        this.a = b;
        this.b = x8cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x8c x8cVar = this.b;
        switch (b) {
            case 0:
                if (x8cVar.i()) {
                    x8cVar.j();
                    return;
                }
                return;
            default:
                n8c n8cVar = x8cVar.K;
                n8cVar.F1(true);
                l8c l8cVar = x8cVar.y;
                l8cVar.F1(true);
                x8cVar.N.a(true, true);
                pl.X3(l8cVar);
                pl.X3(n8cVar);
                return;
        }
    }
}
