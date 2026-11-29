package defpackage;
public final class stc implements Runnable {
    public final byte a;
    public final ttc b;

    public stc(ttc ttcVar, byte b) {
        this.a = b;
        this.b = ttcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ttc ttcVar = this.b;
        switch (b) {
            case 0:
                hm.c3(new stc(ttcVar, (byte) 1));
                return;
            default:
                ttcVar.a();
                return;
        }
    }
}
