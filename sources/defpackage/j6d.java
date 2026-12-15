package defpackage;
public final class j6d implements Runnable {
    public final byte a = 1;
    public final l6d b;
    public final k6d c;
    public final z5d d;

    public j6d(l6d l6dVar, z5d z5dVar, k6d k6dVar) {
        this.b = l6dVar;
        this.d = z5dVar;
        this.c = k6dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z5d z5dVar = this.d;
        k6d k6dVar = this.c;
        l6d l6dVar = this.b;
        switch (b) {
            case 0:
                if (z5dVar != null) {
                    l6dVar.a(k6dVar, z5dVar);
                    return;
                } else if (k6dVar.e != null) {
                    l6dVar.c(k6dVar);
                    return;
                } else {
                    l6dVar.e(k6dVar);
                    return;
                }
            default:
                l6dVar.a(k6dVar, z5dVar);
                return;
        }
    }

    public j6d(l6d l6dVar, k6d k6dVar, z5d z5dVar) {
        this.b = l6dVar;
        this.c = k6dVar;
        this.d = z5dVar;
    }
}
