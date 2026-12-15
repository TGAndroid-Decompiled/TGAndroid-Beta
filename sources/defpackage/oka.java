package defpackage;
public final class oka implements Runnable {
    public final byte a;
    public final zka b;

    public oka(zka zkaVar, byte b) {
        this.a = b;
        this.b = zkaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zka zkaVar = this.b;
        switch (b) {
            case 0:
                zkaVar.d0();
                return;
            case 1:
                v11.u(zkaVar.getParentActivity(), hi6.M0(2131752113, null));
                return;
            default:
                zkaVar.c.h3.O(true);
                return;
        }
    }
}
