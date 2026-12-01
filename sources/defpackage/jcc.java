package defpackage;
public final class jcc implements ed {
    public final byte a;
    public final scc b;

    public jcc(scc sccVar, byte b) {
        this.a = b;
        this.b = sccVar;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        scc sccVar = this.b;
        switch (b) {
            case 0:
                sccVar.finishFragment();
                return;
            case 1:
                sccVar.F0();
                sccVar.finishFragment();
                return;
            case 2:
                sccVar.S = "";
                sccVar.I0(false);
                return;
            case 3:
                sccVar.n0();
                return;
            default:
                sccVar.t0();
                return;
        }
    }
}
