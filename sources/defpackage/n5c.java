package defpackage;
public final class n5c implements Runnable {
    public final byte a;
    public final p5c b;
    public final o5c c;

    public n5c(p5c p5cVar, o5c o5cVar, byte b) {
        this.a = b;
        this.b = p5cVar;
        this.c = o5cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o5c o5cVar = this.c;
        p5c p5cVar = this.b;
        switch (b) {
            case 0:
                p5cVar.a(o5cVar);
                return;
            case 1:
                p5cVar.a(o5cVar);
                return;
            default:
                p5cVar.a(o5cVar);
                return;
        }
    }
}
