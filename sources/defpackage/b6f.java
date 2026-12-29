package defpackage;
public final class b6f implements re {
    public final byte a;
    public final i6f b;

    public b6f(i6f i6fVar, byte b) {
        this.a = b;
        this.b = i6fVar;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        i6f i6fVar = this.b;
        switch (b) {
            case 0:
                i6fVar.J0();
                i6fVar.finishFragment();
                return;
            case 1:
                i6fVar.U = "";
                i6fVar.M0(false);
                return;
            case 2:
                i6fVar.q0();
                return;
            case 3:
                i6fVar.w0();
                return;
            default:
                i6fVar.finishFragment();
                return;
        }
    }
}
