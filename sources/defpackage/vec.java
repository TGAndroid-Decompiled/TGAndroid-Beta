package defpackage;
public final class vec implements nd {
    public final byte a;
    public final efc b;

    public vec(efc efcVar, byte b) {
        this.a = b;
        this.b = efcVar;
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        efc efcVar = this.b;
        switch (b) {
            case 0:
                efcVar.finishFragment();
                return;
            case 1:
                efcVar.G0();
                efcVar.finishFragment();
                return;
            case 2:
                efcVar.S = "";
                efcVar.J0(false);
                return;
            case 3:
                efcVar.o0();
                return;
            default:
                efcVar.u0();
                return;
        }
    }
}
