package defpackage;
public final class v1d implements Runnable {
    public final byte a = 0;
    public final x1d b;
    public final w1d c;
    public final l1d d;

    public v1d(x1d x1dVar, l1d l1dVar, w1d w1dVar) {
        this.b = x1dVar;
        this.d = l1dVar;
        this.c = w1dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l1d l1dVar = this.d;
        w1d w1dVar = this.c;
        x1d x1dVar = this.b;
        switch (b) {
            case 0:
                if (l1dVar != null) {
                    x1dVar.a(w1dVar, l1dVar);
                    return;
                } else if (w1dVar.e != null) {
                    x1dVar.c(w1dVar);
                    return;
                } else {
                    x1dVar.e(w1dVar);
                    return;
                }
            default:
                x1dVar.a(w1dVar, l1dVar);
                return;
        }
    }

    public v1d(x1d x1dVar, w1d w1dVar, l1d l1dVar) {
        this.b = x1dVar;
        this.c = w1dVar;
        this.d = l1dVar;
    }
}
