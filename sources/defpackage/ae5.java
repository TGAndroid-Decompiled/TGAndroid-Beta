package defpackage;
public final class ae5 implements jhe {
    public final byte a;
    public final jhe b;

    public ae5(jhe jheVar, byte b) {
        this.a = b;
        this.b = jheVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        jhe jheVar = this.b;
        switch (b) {
            case 0:
                jheVar.a((re5) obj, (String) obj2);
                return;
            default:
                jheVar.a((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
