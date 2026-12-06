package defpackage;
public final class m8c implements Runnable {
    public final byte a;
    public final d9c b;

    public m8c(d9c d9cVar, byte b) {
        this.a = b;
        this.b = d9cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d9c d9cVar = this.b;
        switch (b) {
            case 0:
                if (d9cVar.i()) {
                    d9cVar.j();
                    return;
                }
                return;
            default:
                t8c t8cVar = d9cVar.K;
                t8cVar.G1(true);
                r8c r8cVar = d9cVar.y;
                r8cVar.G1(true);
                d9cVar.N.a(true, true);
                ul.X3(r8cVar);
                ul.X3(t8cVar);
                return;
        }
    }
}
