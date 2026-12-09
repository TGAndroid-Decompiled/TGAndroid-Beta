package defpackage;
public final class no4 implements Runnable {
    public final byte a;
    public final mwb b;

    public no4(mwb mwbVar, byte b) {
        this.a = b;
        this.b = mwbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mwb mwbVar = this.b;
        switch (b) {
            case 0:
                dv7.e().k(276, mwbVar, Boolean.TRUE, null, -1);
                return;
            default:
                mwbVar.r();
                return;
        }
    }
}
