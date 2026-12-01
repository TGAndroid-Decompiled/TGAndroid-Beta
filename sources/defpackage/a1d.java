package defpackage;
public final class a1d implements Runnable {
    public final byte a = 1;
    public final c1d b;
    public final b1d c;
    public final r0d d;

    public a1d(c1d c1dVar, r0d r0dVar, b1d b1dVar) {
        this.b = c1dVar;
        this.d = r0dVar;
        this.c = b1dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r0d r0dVar = this.d;
        b1d b1dVar = this.c;
        c1d c1dVar = this.b;
        switch (b) {
            case 0:
                if (r0dVar != null) {
                    c1dVar.a(b1dVar, r0dVar);
                    return;
                } else if (b1dVar.e != null) {
                    c1dVar.c(b1dVar);
                    return;
                } else {
                    c1dVar.e(b1dVar);
                    return;
                }
            default:
                c1dVar.a(b1dVar, r0dVar);
                return;
        }
    }

    public a1d(c1d c1dVar, b1d b1dVar, r0d r0dVar) {
        this.b = c1dVar;
        this.c = b1dVar;
        this.d = r0dVar;
    }
}
