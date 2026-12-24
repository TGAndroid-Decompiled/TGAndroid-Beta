package defpackage;
public final class s9d implements Runnable {
    public final byte a = 0;
    public final u9d b;
    public final t9d c;
    public final i9d d;

    public s9d(u9d u9dVar, i9d i9dVar, t9d t9dVar) {
        this.b = u9dVar;
        this.d = i9dVar;
        this.c = t9dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i9d i9dVar = this.d;
        t9d t9dVar = this.c;
        u9d u9dVar = this.b;
        switch (b) {
            case 0:
                if (i9dVar != null) {
                    u9dVar.a(t9dVar, i9dVar);
                    return;
                } else if (t9dVar.e != null) {
                    u9dVar.c(t9dVar);
                    return;
                } else {
                    u9dVar.e(t9dVar);
                    return;
                }
            default:
                u9dVar.a(t9dVar, i9dVar);
                return;
        }
    }

    public s9d(u9d u9dVar, t9d t9dVar, i9d i9dVar) {
        this.b = u9dVar;
        this.c = t9dVar;
        this.d = i9dVar;
    }
}
