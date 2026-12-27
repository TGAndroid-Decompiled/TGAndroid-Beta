package defpackage;
public final class p2f implements Runnable {
    public final byte a = 0;
    public final r2f b;
    public final q2f c;
    public final f2f d;

    public p2f(r2f r2fVar, f2f f2fVar, q2f q2fVar) {
        this.b = r2fVar;
        this.d = f2fVar;
        this.c = q2fVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f2f f2fVar = this.d;
        q2f q2fVar = this.c;
        r2f r2fVar = this.b;
        switch (b) {
            case 0:
                if (f2fVar != null) {
                    r2fVar.a(q2fVar, f2fVar);
                    return;
                } else if (q2fVar.e != null) {
                    r2fVar.c(q2fVar);
                    return;
                } else {
                    r2fVar.e(q2fVar);
                    return;
                }
            default:
                r2fVar.a(q2fVar, f2fVar);
                return;
        }
    }

    public p2f(r2f r2fVar, q2f q2fVar, f2f f2fVar) {
        this.b = r2fVar;
        this.c = q2fVar;
        this.d = f2fVar;
    }
}
