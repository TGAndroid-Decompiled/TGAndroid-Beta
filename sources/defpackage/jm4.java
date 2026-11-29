package defpackage;
public final class jm4 implements Runnable {
    public final byte a;
    public final arb b;

    public jm4(arb arbVar, byte b) {
        this.a = b;
        this.b = arbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        arb arbVar = this.b;
        switch (b) {
            case 0:
                op7.e().k(274, arbVar, Boolean.TRUE, null, -1);
                return;
            default:
                arbVar.r();
                return;
        }
    }
}
