package defpackage;
public final class cia implements Runnable {
    public final byte a;
    public final nia b;

    public cia(nia niaVar, byte b) {
        this.a = b;
        this.b = niaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nia niaVar = this.b;
        switch (b) {
            case 0:
                niaVar.c0();
                return;
            case 1:
                l11.u(niaVar.getParentActivity(), ag6.M0(2131752111, null));
                return;
            default:
                niaVar.c.g3.O(true);
                return;
        }
    }
}
