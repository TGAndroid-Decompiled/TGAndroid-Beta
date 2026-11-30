package defpackage;
public final class s4c implements Runnable {
    public final byte a;
    public final j5c b;

    public s4c(j5c j5cVar, byte b) {
        this.a = b;
        this.b = j5cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j5c j5cVar = this.b;
        switch (b) {
            case 0:
                if (j5cVar.i()) {
                    j5cVar.j();
                    return;
                }
                return;
            default:
                z4c z4cVar = j5cVar.K;
                z4cVar.C1(true);
                x4c x4cVar = j5cVar.y;
                x4cVar.C1(true);
                j5cVar.N.a(true, true);
                hl.W3(x4cVar);
                hl.W3(z4cVar);
                return;
        }
    }
}
