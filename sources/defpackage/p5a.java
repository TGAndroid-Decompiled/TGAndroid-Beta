package defpackage;
public final class p5a implements Runnable {
    public final byte a;
    public final f6a b;
    public final b6a c;

    public p5a(f6a f6aVar, b6a b6aVar, Exception exc) {
        this.a = (byte) 2;
        this.b = f6aVar;
        this.c = b6aVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                f6a f6aVar = this.b;
                b6a b6aVar = this.c;
                ((j3c) f6aVar.e).c(b6aVar.a);
                return;
            case 1:
                f6a f6aVar2 = this.b;
                b6a b6aVar2 = this.c;
                ((j3c) f6aVar2.e).c(b6aVar2.a);
                return;
            default:
                f6a f6aVar3 = this.b;
                b6a b6aVar3 = this.c;
                c6a c6aVar = f6aVar3.e;
                long j = b6aVar3.a;
                j3c j3cVar = (j3c) c6aVar;
                synchronized (j3cVar) {
                    j3cVar.c(j);
                }
                return;
        }
    }

    public p5a(f6a f6aVar, b6a b6aVar, int i, byte b) {
        this.a = b;
        this.b = f6aVar;
        this.c = b6aVar;
    }
}
