package defpackage;
public final class r6c implements Runnable {
    public final byte a;
    public final i7c b;

    public r6c(i7c i7cVar, byte b) {
        this.a = b;
        this.b = i7cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i7c i7cVar = this.b;
        switch (b) {
            case 0:
                if (i7cVar.i()) {
                    i7cVar.j();
                    return;
                }
                return;
            default:
                y6c y6cVar = i7cVar.K;
                y6cVar.G1(true);
                w6c w6cVar = i7cVar.y;
                w6cVar.G1(true);
                i7cVar.N.a(true, true);
                ol.W3(w6cVar);
                ol.W3(y6cVar);
                return;
        }
    }
}
