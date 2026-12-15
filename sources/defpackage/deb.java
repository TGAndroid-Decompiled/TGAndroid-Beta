package defpackage;
public final class deb implements Runnable {
    public final byte a;
    public final qeb b;

    public deb(qeb qebVar, byte b) {
        this.a = b;
        this.b = qebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qeb qebVar = this.b;
        switch (b) {
            case 0:
                qebVar.j1.f();
                return;
            case 1:
                qebVar.j1.f();
                return;
            case 2:
                qebVar.dismiss();
                qy6.d0(qebVar.a).i2(qebVar.getContext(), qebVar.I1, 1, qebVar.B1, false, false);
                return;
            case 3:
                mj7.s1(qebVar.a).I3("stickers", qebVar.B1, 1, null);
                return;
            default:
                qebVar.dismiss();
                qy6.d0(qebVar.a).i2(qebVar.getContext(), qebVar.I1, 1, qebVar.B1, false, false);
                return;
        }
    }
}
