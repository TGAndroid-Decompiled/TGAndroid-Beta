package defpackage;
public final class hxc implements Runnable {
    public final byte a;
    public final mxc b;

    public hxc(mxc mxcVar, byte b) {
        this.a = b;
        this.b = mxcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mxc mxcVar = this.b;
        switch (b) {
            case 0:
                mxcVar.S1.O(true);
                return;
            default:
                mxcVar.S1.O(false);
                return;
        }
    }
}
