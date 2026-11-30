package defpackage;
public final class una implements Runnable {
    public final byte a;
    public final qoa b;

    public una(qoa qoaVar, byte b) {
        this.a = b;
        this.b = qoaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qoa qoaVar = this.b;
        switch (b) {
            case 0:
                qoaVar.setVisibility(8);
                return;
            default:
                qoaVar.setVisibility(8);
                return;
        }
    }
}
