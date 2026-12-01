package defpackage;
public final class twa implements ed {
    public final byte a;
    public final tza b;

    public twa(tza tzaVar, byte b) {
        this.a = b;
        this.b = tzaVar;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        tza tzaVar = this.b;
        switch (b) {
            case 0:
                tzaVar.S1();
                return;
            case 1:
                zvc.N0(tzaVar.a, tzaVar.H0, tzaVar.getContext());
                return;
            default:
                tzaVar.S1();
                return;
        }
    }
}
