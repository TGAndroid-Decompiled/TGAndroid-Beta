package defpackage;
public final class m2c implements Runnable {
    public final byte a;
    public final w2c b;

    public m2c(w2c w2cVar, byte b) {
        this.a = b;
        this.b = w2cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w2c w2cVar = this.b;
        switch (b) {
            case 0:
                u2c u2cVar = w2cVar.N;
                if (u2cVar != null) {
                    long j = u2cVar.a;
                    if (j > 0) {
                        w2cVar.I = j;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                q2c q2cVar = w2cVar.a;
                if (q2cVar != null) {
                    q2cVar.b0();
                    return;
                }
                return;
            default:
                q2c q2cVar2 = w2cVar.a;
                if (q2cVar2 != null) {
                    q2cVar2.y();
                    return;
                }
                return;
        }
    }
}
