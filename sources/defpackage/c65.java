package defpackage;
public final class c65 implements yjc {
    public final byte a;
    public final yjc b;

    public c65(yjc yjcVar, byte b) {
        this.a = b;
        this.b = yjcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        yjc yjcVar = this.b;
        switch (b) {
            case 0:
                yjcVar.a((v65) obj, (String) obj2);
                return;
            default:
                yjcVar.a((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
