package defpackage;
public final class b45 implements ggc {
    public final byte a;
    public final ggc b;

    public b45(ggc ggcVar, byte b) {
        this.a = b;
        this.b = ggcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ggc ggcVar = this.b;
        switch (b) {
            case 0:
                ggcVar.a((u45) obj, (String) obj2);
                return;
            default:
                ggcVar.a((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
