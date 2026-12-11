package defpackage;
public final class bja implements Runnable {
    public final byte a;
    public final mja b;

    public bja(mja mjaVar, byte b) {
        this.a = b;
        this.b = mjaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mja mjaVar = this.b;
        switch (b) {
            case 0:
                mjaVar.d0();
                return;
            case 1:
                v11.u(mjaVar.getParentActivity(), jh6.M0(2131752113, null));
                return;
            default:
                mjaVar.c.h3.O(true);
                return;
        }
    }
}
