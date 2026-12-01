package defpackage;
public final class en4 implements Runnable {
    public final byte a;
    public final btb b;

    public en4(btb btbVar, byte b) {
        this.a = b;
        this.b = btbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        btb btbVar = this.b;
        switch (b) {
            case 0:
                nr7.e().k(274, btbVar, Boolean.TRUE, null, -1);
                return;
            default:
                btbVar.r();
                return;
        }
    }
}
