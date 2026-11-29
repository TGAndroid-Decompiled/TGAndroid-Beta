package defpackage;
public final class bea implements Runnable {
    public final byte a;
    public final mea b;

    public bea(mea meaVar, byte b) {
        this.a = b;
        this.b = meaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mea meaVar = this.b;
        switch (b) {
            case 0:
                meaVar.c0();
                return;
            case 1:
                m11.u(meaVar.getParentActivity(), nd6.M0(2131752087, null));
                return;
            default:
                meaVar.c.g3.O(true);
                return;
        }
    }
}
