package defpackage;
public final class nbb implements Runnable {
    public final byte a;
    public final qbb b;

    public nbb(qbb qbbVar, byte b) {
        this.a = b;
        this.b = qbbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qbb qbbVar = this.b;
        switch (b) {
            case 0:
                qbbVar.u = false;
                qbbVar.w = true;
                es7.f(qbbVar.c).k(330, qbbVar, Boolean.FALSE);
                return;
            case 1:
                qbbVar.z = false;
                return;
            case 2:
                qbbVar.k.clear();
                qbbVar.d(true);
                return;
            default:
                es7.f(qbbVar.c).k(330, qbbVar);
                return;
        }
    }
}
