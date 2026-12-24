package defpackage;
public final class q6a implements Runnable {
    public final byte a;
    public final f7a b;
    public final b7a c;

    public q6a(f7a f7aVar, b7a b7aVar, Exception exc) {
        this.a = (byte) 2;
        this.b = f7aVar;
        this.c = b7aVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                f7a f7aVar = this.b;
                b7a b7aVar = this.c;
                ((p4c) f7aVar.e).c(b7aVar.a);
                return;
            case 1:
                f7a f7aVar2 = this.b;
                b7a b7aVar2 = this.c;
                ((p4c) f7aVar2.e).c(b7aVar2.a);
                return;
            default:
                f7a f7aVar3 = this.b;
                b7a b7aVar3 = this.c;
                c7a c7aVar = f7aVar3.e;
                long j = b7aVar3.a;
                p4c p4cVar = (p4c) c7aVar;
                synchronized (p4cVar) {
                    p4cVar.c(j);
                }
                return;
        }
    }

    public q6a(f7a f7aVar, b7a b7aVar, int i, byte b) {
        this.a = b;
        this.b = f7aVar;
        this.c = b7aVar;
    }
}
