package defpackage;
public final class mo4 implements Runnable {
    public final byte a;
    public final iwb b;

    public mo4(iwb iwbVar, byte b) {
        this.a = b;
        this.b = iwbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iwb iwbVar = this.b;
        switch (b) {
            case 0:
                ru7.e().k(276, iwbVar, Boolean.TRUE, null, -1);
                return;
            default:
                iwbVar.r();
                return;
        }
    }
}
