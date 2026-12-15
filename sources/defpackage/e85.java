package defpackage;
public final class e85 implements qmc {
    public final byte a;
    public final qmc b;

    public e85(qmc qmcVar, byte b) {
        this.a = b;
        this.b = qmcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        qmc qmcVar = this.b;
        switch (b) {
            case 0:
                qmcVar.a((y85) obj, (String) obj2);
                return;
            default:
                qmcVar.a((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
