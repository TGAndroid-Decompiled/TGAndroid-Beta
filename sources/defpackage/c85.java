package defpackage;
public final class c85 implements jmc {
    public final byte a;
    public final jmc b;

    public c85(jmc jmcVar, byte b) {
        this.a = b;
        this.b = jmcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        jmc jmcVar = this.b;
        switch (b) {
            case 0:
                jmcVar.a((w85) obj, (String) obj2);
                return;
            default:
                jmcVar.a((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
