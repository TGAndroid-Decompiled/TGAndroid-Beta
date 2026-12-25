package defpackage;
public final class i6c implements Runnable {
    public final byte a;
    public final k6c b;
    public final j6c c;

    public i6c(k6c k6cVar, j6c j6cVar, byte b) {
        this.a = b;
        this.b = k6cVar;
        this.c = j6cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j6c j6cVar = this.c;
        k6c k6cVar = this.b;
        switch (b) {
            case 0:
                k6cVar.a(j6cVar);
                return;
            case 1:
                k6cVar.a(j6cVar);
                return;
            default:
                k6cVar.a(j6cVar);
                return;
        }
    }
}
