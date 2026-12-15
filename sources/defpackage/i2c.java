package defpackage;
public final class i2c implements Runnable {
    public final byte a;
    public final s2c b;

    public i2c(s2c s2cVar, byte b) {
        this.a = b;
        this.b = s2cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s2c s2cVar = this.b;
        switch (b) {
            case 0:
                q2c q2cVar = s2cVar.N;
                if (q2cVar != null) {
                    long j = q2cVar.a;
                    if (j > 0) {
                        s2cVar.I = j;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                m2c m2cVar = s2cVar.a;
                if (m2cVar != null) {
                    m2cVar.b0();
                    return;
                }
                return;
            default:
                m2c m2cVar2 = s2cVar.a;
                if (m2cVar2 != null) {
                    m2cVar2.y();
                    return;
                }
                return;
        }
    }
}
