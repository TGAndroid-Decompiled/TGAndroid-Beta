package defpackage;
public final class pxa implements md {
    public final byte a;
    public final p0b b;

    public pxa(p0b p0bVar, byte b) {
        this.a = b;
        this.b = p0bVar;
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        p0b p0bVar = this.b;
        switch (b) {
            case 0:
                p0bVar.S1();
                return;
            case 1:
                xwc.O0(p0bVar.a, p0bVar.H0, p0bVar.getContext());
                return;
            default:
                p0bVar.S1();
                return;
        }
    }
}
