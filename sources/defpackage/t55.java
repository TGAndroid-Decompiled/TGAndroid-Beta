package defpackage;
public final class t55 implements jic {
    public final byte a;
    public final jic b;

    public t55(jic jicVar, byte b) {
        this.a = b;
        this.b = jicVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        jic jicVar = this.b;
        switch (b) {
            case 0:
                jicVar.a((m65) obj, (String) obj2);
                return;
            default:
                jicVar.a((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
