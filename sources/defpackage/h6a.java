package defpackage;
public final class h6a implements Runnable {
    public final byte a;
    public final y6a b;
    public final u6a c;

    public h6a(y6a y6aVar, u6a u6aVar, Exception exc) {
        this.a = (byte) 2;
        this.b = y6aVar;
        this.c = u6aVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                y6a y6aVar = this.b;
                u6a u6aVar = this.c;
                ((und) y6aVar.e).c(u6aVar.a);
                return;
            case 1:
                y6a y6aVar2 = this.b;
                u6a u6aVar2 = this.c;
                ((und) y6aVar2.e).c(u6aVar2.a);
                return;
            default:
                y6a y6aVar3 = this.b;
                u6a u6aVar3 = this.c;
                v6a v6aVar = y6aVar3.e;
                long j = u6aVar3.a;
                und undVar = (und) v6aVar;
                synchronized (undVar) {
                    undVar.c(j);
                }
                return;
        }
    }

    public h6a(y6a y6aVar, u6a u6aVar, int i, byte b) {
        this.a = b;
        this.b = y6aVar;
        this.c = u6aVar;
    }
}
