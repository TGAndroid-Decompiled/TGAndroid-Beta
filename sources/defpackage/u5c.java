package defpackage;
public final class u5c implements Runnable {
    public final byte a;
    public final l6c b;

    public u5c(l6c l6cVar, byte b) {
        this.a = b;
        this.b = l6cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l6c l6cVar = this.b;
        switch (b) {
            case 0:
                if (l6cVar.i()) {
                    l6cVar.j();
                    return;
                }
                return;
            default:
                b6c b6cVar = l6cVar.K;
                b6cVar.F1(true);
                z5c z5cVar = l6cVar.y;
                z5cVar.F1(true);
                l6cVar.N.a(true, true);
                gl.W3(z5cVar);
                gl.W3(b6cVar);
                return;
        }
    }
}
