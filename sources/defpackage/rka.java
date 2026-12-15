package defpackage;
public final class rka implements Runnable {
    public final byte a;
    public final cla b;

    public rka(cla claVar, byte b) {
        this.a = b;
        this.b = claVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cla claVar = this.b;
        switch (b) {
            case 0:
                claVar.d0();
                return;
            case 1:
                v11.u(claVar.getParentActivity(), ki6.M0(2131752113, null));
                return;
            default:
                claVar.c.h3.O(true);
                return;
        }
    }
}
