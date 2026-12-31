package defpackage;
public final class i7f implements Runnable {
    public final byte a;
    public final z7f b;

    public i7f(z7f z7fVar, byte b) {
        this.a = b;
        this.b = z7fVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z7f z7fVar = this.b;
        switch (b) {
            case 0:
                if (z7fVar.i()) {
                    z7fVar.j();
                    return;
                }
                return;
            default:
                q7f q7fVar = z7fVar.N;
                q7fVar.I1(true);
                o7f o7fVar = z7fVar.y;
                o7fVar.I1(true);
                z7fVar.Q.a(true, true);
                pm.a4(o7fVar);
                pm.a4(q7fVar);
                return;
        }
    }
}
