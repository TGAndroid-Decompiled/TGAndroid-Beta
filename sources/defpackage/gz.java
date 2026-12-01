package defpackage;
public final class gz implements Runnable {
    public final byte a;
    public final qz b;

    public gz(qz qzVar, byte b) {
        this.a = b;
        this.b = qzVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qz qzVar = this.b;
        switch (b) {
            case 0:
                qzVar.onBackPressed();
                return;
            default:
                qzVar.V0();
                return;
        }
    }
}
