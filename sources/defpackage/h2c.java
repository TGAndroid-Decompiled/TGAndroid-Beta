package defpackage;
public final class h2c implements Runnable {
    public final byte a;
    public final i2c b;

    public h2c(i2c i2cVar, byte b) {
        this.a = b;
        this.b = i2cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i2c i2cVar = this.b;
        switch (b) {
            case 0:
                i2cVar.F = null;
                if (i2cVar.G != -1) {
                    i2cVar.H.getNotificationCenter().j(i2cVar.G);
                    i2cVar.G = -1;
                    return;
                }
                return;
            default:
                i2cVar.F = null;
                if (i2cVar.G != -1) {
                    i2cVar.H.getNotificationCenter().j(i2cVar.G);
                    i2cVar.G = -1;
                    return;
                }
                return;
        }
    }
}
