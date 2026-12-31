package defpackage;
public final class sab implements yjf {
    public final byte a;
    public final tab b;

    public sab(tab tabVar, byte b) {
        this.a = b;
        this.b = tabVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        tab tabVar = this.b;
        dpd dpdVar = (dpd) obj;
        switch (b) {
            case 0:
                tabVar.d(dpdVar);
                return;
            default:
                tabVar.b(dpdVar);
                return;
        }
    }
}
