package defpackage;
public final class b2c implements Runnable {
    public final byte a;
    public final k2c b;

    public b2c(k2c k2cVar, byte b) {
        this.a = b;
        this.b = k2cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k2c k2cVar = this.b;
        switch (b) {
            case 0:
                i2c i2cVar = k2cVar.N;
                if (i2cVar != null) {
                    long j = i2cVar.a;
                    if (j > 0) {
                        k2cVar.I = j;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                e2c e2cVar = k2cVar.a;
                if (e2cVar != null) {
                    e2cVar.b0();
                    return;
                }
                return;
            default:
                e2c e2cVar2 = k2cVar.a;
                if (e2cVar2 != null) {
                    e2cVar2.y();
                    return;
                }
                return;
        }
    }
}
