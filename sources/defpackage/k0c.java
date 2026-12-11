package defpackage;
public final class k0c implements Runnable {
    public final byte a;
    public final t0c b;

    public k0c(t0c t0cVar, byte b) {
        this.a = b;
        this.b = t0cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t0c t0cVar = this.b;
        switch (b) {
            case 0:
                r0c r0cVar = t0cVar.N;
                if (r0cVar != null) {
                    long j = r0cVar.a;
                    if (j > 0) {
                        t0cVar.I = j;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                n0c n0cVar = t0cVar.a;
                if (n0cVar != null) {
                    n0cVar.S1();
                    return;
                }
                return;
            default:
                n0c n0cVar2 = t0cVar.a;
                if (n0cVar2 != null) {
                    n0cVar2.U();
                    return;
                }
                return;
        }
    }
}
