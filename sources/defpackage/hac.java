package defpackage;
public final class hac implements fe {
    public final byte a;
    public final rac b;

    public hac(rac racVar, byte b) {
        this.a = b;
        this.b = racVar;
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        rac racVar = this.b;
        switch (b) {
            case 0:
                racVar.finishFragment();
                return;
            case 1:
                racVar.G0();
                racVar.finishFragment();
                return;
            case 2:
                racVar.S = "";
                racVar.J0(false);
                return;
            case 3:
                racVar.o0();
                return;
            default:
                racVar.u0();
                return;
        }
    }
}
