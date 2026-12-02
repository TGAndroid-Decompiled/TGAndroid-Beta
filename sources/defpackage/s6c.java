package defpackage;
public final class s6c implements Runnable {
    public final byte a;
    public final j7c b;

    public s6c(j7c j7cVar, byte b) {
        this.a = b;
        this.b = j7cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j7c j7cVar = this.b;
        switch (b) {
            case 0:
                if (j7cVar.i()) {
                    j7cVar.j();
                    return;
                }
                return;
            default:
                z6c z6cVar = j7cVar.K;
                z6cVar.G1(true);
                x6c x6cVar = j7cVar.y;
                x6cVar.G1(true);
                j7cVar.N.a(true, true);
                ol.W3(x6cVar);
                ol.W3(z6cVar);
                return;
        }
    }
}
