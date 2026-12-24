package defpackage;
public final class oma implements Runnable {
    public final byte a;
    public final bna b;

    public oma(bna bnaVar, byte b) {
        this.a = b;
        this.b = bnaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bna bnaVar = this.b;
        switch (b) {
            case 0:
                bnaVar.c0();
                return;
            case 1:
                s11.u(bnaVar.getParentActivity(), wi6.M0(2131752110, null));
                return;
            default:
                bnaVar.c.g3.O(true);
                return;
        }
    }
}
