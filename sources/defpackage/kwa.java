package defpackage;
public final class kwa implements Runnable {
    public final byte a;
    public final mwa b;

    public kwa(mwa mwaVar, byte b) {
        this.a = b;
        this.b = mwaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mwa mwaVar = this.b;
        switch (b) {
            case 0:
                mwaVar.post(new kwa(mwaVar, (byte) 1));
                return;
            default:
                mwaVar.f0.N0 = true;
                mwaVar.L.clear();
                mwaVar.M.clear();
                mwaVar.N.clear();
                mwaVar.invalidate();
                return;
        }
    }
}
