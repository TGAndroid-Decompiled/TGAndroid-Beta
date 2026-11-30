package defpackage;
public final class cx0 implements Runnable {
    public final byte a;
    public final mpa b;

    public cx0(mpa mpaVar, byte b) {
        this.a = b;
        this.b = mpaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mpa mpaVar = this.b;
        switch (b) {
            case 0:
                mpaVar.a(true);
                return;
            case 1:
                mpaVar.a(true);
                return;
            case 2:
                if (!mpaVar.I && mpaVar.U) {
                    mpaVar.c();
                    return;
                }
                return;
            default:
                mpaVar.a(true);
                return;
        }
    }
}
