package defpackage;
public final class dp1 implements Runnable {
    public final byte a;
    public final qba b;

    public dp1(qba qbaVar, byte b) {
        this.a = b;
        this.b = qbaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qba qbaVar = this.b;
        switch (b) {
            case 0:
                if (!qbaVar.Q) {
                    qbaVar.Q = true;
                    qbaVar.a(new dp1(qbaVar, (byte) 2), false);
                    qbaVar.s.invalidate();
                    return;
                }
                return;
            case 1:
                qbaVar.dismiss();
                return;
            case 2:
                qbaVar.getClass();
                cn.g3(new dp1(qbaVar, (byte) 4));
                return;
            case 3:
                cn.g3(new dp1(qbaVar, (byte) 5));
                return;
            case 4:
                qbaVar.c();
                return;
            default:
                qbaVar.b();
                return;
        }
    }
}
