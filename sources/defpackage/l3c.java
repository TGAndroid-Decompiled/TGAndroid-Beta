package defpackage;
public final class l3c implements Runnable {
    public final byte a;
    public final c4c b;

    public l3c(c4c c4cVar, byte b) {
        this.a = b;
        this.b = c4cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c4c c4cVar = this.b;
        switch (b) {
            case 0:
                if (c4cVar.i()) {
                    c4cVar.j();
                    return;
                }
                return;
            default:
                s3c s3cVar = c4cVar.K;
                s3cVar.C1(true);
                q3c q3cVar = c4cVar.y;
                q3cVar.C1(true);
                c4cVar.N.a(true, true);
                gl.W3(q3cVar);
                gl.W3(s3cVar);
                return;
        }
    }
}
