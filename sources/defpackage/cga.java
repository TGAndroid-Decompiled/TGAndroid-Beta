package defpackage;
public final class cga implements Runnable {
    public final byte a;
    public final nga b;

    public cga(nga ngaVar, byte b) {
        this.a = b;
        this.b = ngaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nga ngaVar = this.b;
        switch (b) {
            case 0:
                ngaVar.b0();
                return;
            case 1:
                y01.u(ngaVar.getParentActivity(), ue6.M0(2131752111, null));
                return;
            default:
                ngaVar.c.g3.O(true);
                return;
        }
    }
}
