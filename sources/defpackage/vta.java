package defpackage;
public final class vta implements Runnable {
    public final byte a;
    public final qua b;

    public vta(qua quaVar, byte b) {
        this.a = b;
        this.b = quaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qua quaVar = this.b;
        switch (b) {
            case 0:
                quaVar.setVisibility(8);
                return;
            default:
                quaVar.setVisibility(8);
                return;
        }
    }
}
