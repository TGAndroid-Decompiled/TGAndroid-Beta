package defpackage;
public final class i65 implements fkc {
    public final byte a;
    public final fkc b;

    public i65(fkc fkcVar, byte b) {
        this.a = b;
        this.b = fkcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        fkc fkcVar = this.b;
        switch (b) {
            case 0:
                fkcVar.a((b75) obj, (String) obj2);
                return;
            default:
                fkcVar.a((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
