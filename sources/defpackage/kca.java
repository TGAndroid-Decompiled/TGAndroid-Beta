package defpackage;
public final class kca implements Runnable {
    public final byte a;
    public final qca b;

    public kca(qca qcaVar, byte b) {
        this.a = b;
        this.b = qcaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qca qcaVar = this.b;
        switch (b) {
            case 0:
                qcaVar.Z0(true);
                return;
            case 1:
                qcaVar.e1(true, false);
                return;
            case 2:
                qcaVar.U0();
                return;
            case 3:
                qcaVar.e1(true, false);
                return;
            case 4:
                qcaVar.e1(true, false);
                return;
            case 5:
                qcaVar.e1(true, false);
                return;
            case 6:
                qcaVar.Y1.clear();
                qcaVar.Z1.clear();
                qcaVar.dismiss();
                return;
            default:
                qcaVar.dismiss();
                return;
        }
    }
}
