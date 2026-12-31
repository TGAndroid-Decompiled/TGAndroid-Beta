package defpackage;
public final class o4g implements Runnable {
    public final byte a = 0;
    public final q4g b;
    public final p4g c;
    public final e4g d;

    public o4g(q4g q4gVar, e4g e4gVar, p4g p4gVar) {
        this.b = q4gVar;
        this.d = e4gVar;
        this.c = p4gVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e4g e4gVar = this.d;
        p4g p4gVar = this.c;
        q4g q4gVar = this.b;
        switch (b) {
            case 0:
                if (e4gVar != null) {
                    q4gVar.a(p4gVar, e4gVar);
                    return;
                } else if (p4gVar.e != null) {
                    q4gVar.c(p4gVar);
                    return;
                } else {
                    q4gVar.e(p4gVar);
                    return;
                }
            default:
                q4gVar.a(p4gVar, e4gVar);
                return;
        }
    }

    public o4g(q4g q4gVar, p4g p4gVar, e4g e4gVar) {
        this.b = q4gVar;
        this.c = p4gVar;
        this.d = e4gVar;
    }
}
