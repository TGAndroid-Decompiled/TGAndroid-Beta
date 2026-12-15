package defpackage;
public final class h6d implements Runnable {
    public final byte a = 1;
    public final j6d b;
    public final i6d c;
    public final x5d d;

    public h6d(j6d j6dVar, x5d x5dVar, i6d i6dVar) {
        this.b = j6dVar;
        this.d = x5dVar;
        this.c = i6dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x5d x5dVar = this.d;
        i6d i6dVar = this.c;
        j6d j6dVar = this.b;
        switch (b) {
            case 0:
                if (x5dVar != null) {
                    j6dVar.a(i6dVar, x5dVar);
                    return;
                } else if (i6dVar.e != null) {
                    j6dVar.c(i6dVar);
                    return;
                } else {
                    j6dVar.e(i6dVar);
                    return;
                }
            default:
                j6dVar.a(i6dVar, x5dVar);
                return;
        }
    }

    public h6d(j6d j6dVar, i6d i6dVar, x5d x5dVar) {
        this.b = j6dVar;
        this.c = i6dVar;
        this.d = x5dVar;
    }
}
