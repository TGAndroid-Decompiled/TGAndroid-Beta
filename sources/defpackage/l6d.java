package defpackage;
public final class l6d implements Runnable {
    public final byte a = 0;
    public final n6d b;
    public final m6d c;
    public final b6d d;

    public l6d(n6d n6dVar, b6d b6dVar, m6d m6dVar) {
        this.b = n6dVar;
        this.d = b6dVar;
        this.c = m6dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b6d b6dVar = this.d;
        m6d m6dVar = this.c;
        n6d n6dVar = this.b;
        switch (b) {
            case 0:
                if (b6dVar != null) {
                    n6dVar.a(m6dVar, b6dVar);
                    return;
                } else if (m6dVar.e != null) {
                    n6dVar.c(m6dVar);
                    return;
                } else {
                    n6dVar.e(m6dVar);
                    return;
                }
            default:
                n6dVar.a(m6dVar, b6dVar);
                return;
        }
    }

    public l6d(n6d n6dVar, m6d m6dVar, b6d b6dVar) {
        this.b = n6dVar;
        this.c = m6dVar;
        this.d = b6dVar;
    }
}
