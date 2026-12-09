package defpackage;
public final class g9c implements Runnable {
    public final byte a;
    public final x9c b;

    public g9c(x9c x9cVar, byte b) {
        this.a = b;
        this.b = x9cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x9c x9cVar = this.b;
        switch (b) {
            case 0:
                if (x9cVar.i()) {
                    x9cVar.j();
                    return;
                }
                return;
            default:
                n9c n9cVar = x9cVar.K;
                n9cVar.G1(true);
                l9c l9cVar = x9cVar.y;
                l9cVar.G1(true);
                x9cVar.N.a(true, true);
                bm.Y3(l9cVar);
                bm.Y3(n9cVar);
                return;
        }
    }
}
