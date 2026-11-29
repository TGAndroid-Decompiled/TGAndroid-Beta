package defpackage;
public final class b45 implements kfc {
    public final byte a;
    public final kfc b;

    public b45(kfc kfcVar, byte b) {
        this.a = b;
        this.b = kfcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        kfc kfcVar = this.b;
        switch (b) {
            case 0:
                kfcVar.a((v45) obj, (String) obj2);
                return;
            default:
                kfcVar.a((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
