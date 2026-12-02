package defpackage;
public final class isa implements Runnable {
    public final byte a;
    public final psa b;

    public isa(psa psaVar, byte b) {
        this.a = b;
        this.b = psaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        psa psaVar = this.b;
        switch (b) {
            case 0:
                psaVar.F();
                return;
            default:
                psaVar.X();
                return;
        }
    }
}
