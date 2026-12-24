package defpackage;
public final class gy0 implements Runnable {
    public final byte a;
    public final mxa b;

    public gy0(mxa mxaVar, byte b) {
        this.a = b;
        this.b = mxaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mxa mxaVar = this.b;
        switch (b) {
            case 0:
                mxaVar.a(true);
                return;
            case 1:
                mxaVar.a(true);
                return;
            case 2:
                mxaVar.a(true);
                return;
            case 3:
                if (!mxaVar.I && mxaVar.W) {
                    mxaVar.c();
                    return;
                }
                return;
            default:
                mxaVar.a(true);
                return;
        }
    }
}
