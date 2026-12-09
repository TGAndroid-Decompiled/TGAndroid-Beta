package defpackage;
public final class o4d implements Runnable {
    public final byte a = 0;
    public final q4d b;
    public final p4d c;
    public final e4d d;

    public o4d(q4d q4dVar, e4d e4dVar, p4d p4dVar) {
        this.b = q4dVar;
        this.d = e4dVar;
        this.c = p4dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e4d e4dVar = this.d;
        p4d p4dVar = this.c;
        q4d q4dVar = this.b;
        switch (b) {
            case 0:
                if (e4dVar != null) {
                    q4dVar.a(p4dVar, e4dVar);
                    return;
                } else if (p4dVar.e != null) {
                    q4dVar.c(p4dVar);
                    return;
                } else {
                    q4dVar.e(p4dVar);
                    return;
                }
            default:
                q4dVar.a(p4dVar, e4dVar);
                return;
        }
    }

    public o4d(q4d q4dVar, p4d p4dVar, e4d e4dVar) {
        this.b = q4dVar;
        this.c = p4dVar;
        this.d = e4dVar;
    }
}
