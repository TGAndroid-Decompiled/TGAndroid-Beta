package defpackage;
public final class lka implements Runnable {
    public final byte a;
    public final wka b;

    public lka(wka wkaVar, byte b) {
        this.a = b;
        this.b = wkaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wka wkaVar = this.b;
        switch (b) {
            case 0:
                wkaVar.d0();
                return;
            case 1:
                v11.u(wkaVar.getParentActivity(), fi6.M0(2131752113, null));
                return;
            default:
                wkaVar.c.h3.O(true);
                return;
        }
    }
}
