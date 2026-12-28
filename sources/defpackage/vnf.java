package defpackage;
public final class vnf implements Runnable {
    public final byte a;
    public final wnf b;

    public vnf(wnf wnfVar, byte b) {
        this.a = b;
        this.b = wnfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wnf wnfVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new vnf(wnfVar, (byte) 1));
                return;
            default:
                wnfVar.a();
                return;
        }
    }
}
