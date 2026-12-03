package defpackage;
public final class u55 implements jic {
    public final byte a;
    public final jic b;

    public u55(jic jicVar, byte b) {
        this.a = b;
        this.b = jicVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        jic jicVar = this.b;
        switch (b) {
            case 0:
                jicVar.a((n65) obj, (String) obj2);
                return;
            default:
                jicVar.a((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
