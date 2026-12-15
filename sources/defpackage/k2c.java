package defpackage;
public final class k2c implements Runnable {
    public final byte a;
    public final u2c b;

    public k2c(u2c u2cVar, byte b) {
        this.a = b;
        this.b = u2cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u2c u2cVar = this.b;
        switch (b) {
            case 0:
                s2c s2cVar = u2cVar.N;
                if (s2cVar != null) {
                    long j = s2cVar.a;
                    if (j > 0) {
                        u2cVar.I = j;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                o2c o2cVar = u2cVar.a;
                if (o2cVar != null) {
                    o2cVar.b0();
                    return;
                }
                return;
            default:
                o2c o2cVar2 = u2cVar.a;
                if (o2cVar2 != null) {
                    o2cVar2.y();
                    return;
                }
                return;
        }
    }
}
