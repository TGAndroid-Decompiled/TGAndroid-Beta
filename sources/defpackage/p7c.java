package defpackage;
public final class p7c implements Runnable {
    public final byte a;
    public final r7c b;
    public final q7c c;

    public p7c(r7c r7cVar, q7c q7cVar, byte b) {
        this.a = b;
        this.b = r7cVar;
        this.c = q7cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q7c q7cVar = this.c;
        r7c r7cVar = this.b;
        switch (b) {
            case 0:
                r7cVar.a(q7cVar);
                return;
            case 1:
                r7cVar.a(q7cVar);
                return;
            default:
                r7cVar.a(q7cVar);
                return;
        }
    }
}
