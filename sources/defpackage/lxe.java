package defpackage;
public final class lxe implements Runnable {
    public final byte a;
    public final mxe b;

    public lxe(mxe mxeVar, byte b) {
        this.a = b;
        this.b = mxeVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mxe mxeVar = this.b;
        switch (b) {
            case 0:
                mxeVar.F = null;
                if (mxeVar.G != -1) {
                    mxeVar.H.getNotificationCenter().j(mxeVar.G);
                    mxeVar.G = -1;
                    return;
                }
                return;
            default:
                mxeVar.F = null;
                if (mxeVar.G != -1) {
                    mxeVar.H.getNotificationCenter().j(mxeVar.G);
                    mxeVar.G = -1;
                    return;
                }
                return;
        }
    }
}
