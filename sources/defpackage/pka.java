package defpackage;
public final class pka implements Runnable {
    public final byte a;
    public final ala b;

    public pka(ala alaVar, byte b) {
        this.a = b;
        this.b = alaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ala alaVar = this.b;
        switch (b) {
            case 0:
                alaVar.d0();
                return;
            case 1:
                v11.u(alaVar.getParentActivity(), ii6.M0(2131752113, null));
                return;
            default:
                alaVar.c.h3.O(true);
                return;
        }
    }
}
