package defpackage;
public final class j2f implements re {
    public final byte a;
    public final q2f b;

    public j2f(q2f q2fVar, byte b) {
        this.a = b;
        this.b = q2fVar;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        q2f q2fVar = this.b;
        switch (b) {
            case 0:
                q2fVar.J0();
                q2fVar.finishFragment();
                return;
            case 1:
                q2fVar.U = "";
                q2fVar.M0(false);
                return;
            case 2:
                q2fVar.q0();
                return;
            case 3:
                q2fVar.w0();
                return;
            default:
                q2fVar.finishFragment();
                return;
        }
    }
}
