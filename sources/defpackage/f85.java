package defpackage;
public final class f85 implements smc {
    public final byte a;
    public final smc b;

    public f85(smc smcVar, byte b) {
        this.a = b;
        this.b = smcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        smc smcVar = this.b;
        switch (b) {
            case 0:
                smcVar.a((z85) obj, (String) obj2);
                return;
            default:
                smcVar.a((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
