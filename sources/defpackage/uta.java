package defpackage;
public final class uta implements Runnable {
    public final byte a;
    public final bua b;

    public uta(bua buaVar, byte b) {
        this.a = b;
        this.b = buaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bua buaVar = this.b;
        switch (b) {
            case 0:
                buaVar.F();
                return;
            default:
                buaVar.X();
                return;
        }
    }
}
