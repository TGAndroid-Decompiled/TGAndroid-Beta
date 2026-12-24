package defpackage;
public final class o3b implements vd {
    public final byte a;
    public final o6b b;

    public o3b(o6b o6bVar, byte b) {
        this.a = b;
        this.b = o6bVar;
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        o6b o6bVar = this.b;
        switch (b) {
            case 0:
                o6bVar.X1();
                return;
            case 1:
                s4d.P0(o6bVar.a, o6bVar.H0, o6bVar.getContext());
                return;
            default:
                o6bVar.X1();
                return;
        }
    }
}
