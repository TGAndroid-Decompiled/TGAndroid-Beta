package defpackage;
public final class g35 implements zec {
    public final byte a;
    public final zec b;

    public g35(zec zecVar, byte b) {
        this.a = b;
        this.b = zecVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        zec zecVar = this.b;
        switch (b) {
            case 0:
                zecVar.a((z35) obj, (String) obj2);
                return;
            default:
                zecVar.a((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
