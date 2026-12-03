package defpackage;
public final class s55 implements iic {
    public final byte a;
    public final iic b;

    public s55(iic iicVar, byte b) {
        this.a = b;
        this.b = iicVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        iic iicVar = this.b;
        switch (b) {
            case 0:
                iicVar.a((l65) obj, (String) obj2);
                return;
            default:
                iicVar.a((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
