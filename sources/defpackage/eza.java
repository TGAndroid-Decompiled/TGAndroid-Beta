package defpackage;
public final class eza implements nd {
    public final byte a;
    public final d2b b;

    public eza(d2b d2bVar, byte b) {
        this.a = b;
        this.b = d2bVar;
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        d2b d2bVar = this.b;
        switch (b) {
            case 0:
                d2bVar.S1();
                return;
            case 1:
                pyc.O0(d2bVar.a, d2bVar.H0, d2bVar.getContext());
                return;
            default:
                d2bVar.S1();
                return;
        }
    }
}
