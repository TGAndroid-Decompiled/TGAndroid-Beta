package defpackage;
public final class sm4 implements Runnable {
    public final byte a;
    public final xm4 b;
    public final pk9 c;

    public sm4(xm4 xm4Var, pk9 pk9Var, byte b) {
        this.a = b;
        this.b = xm4Var;
        this.c = pk9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pk9 pk9Var = this.c;
        xm4 xm4Var = this.b;
        xm4Var.getClass();
        switch (b) {
            case 0:
                pm.i3(new sm4(xm4Var, pk9Var, (byte) 1), 320L);
                return;
            default:
                pk9Var.a(new ol3(xm4Var, (byte) 9));
                return;
        }
    }
}
