package defpackage;
public final class fp1 implements Runnable {
    public final byte a;
    public final qca b;

    public fp1(qca qcaVar, byte b) {
        this.a = b;
        this.b = qcaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qca qcaVar = this.b;
        switch (b) {
            case 0:
                if (!qcaVar.Q) {
                    qcaVar.Q = true;
                    qcaVar.a(new fp1(qcaVar, (byte) 2), false);
                    qcaVar.s.invalidate();
                    return;
                }
                return;
            case 1:
                qcaVar.dismiss();
                return;
            case 2:
                qcaVar.getClass();
                cn.g3(new fp1(qcaVar, (byte) 4));
                return;
            case 3:
                cn.g3(new fp1(qcaVar, (byte) 5));
                return;
            case 4:
                qcaVar.c();
                return;
            default:
                qcaVar.b();
                return;
        }
    }
}
