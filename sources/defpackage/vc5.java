package defpackage;
public final class vc5 implements rvc {
    public final byte a;
    public final rvc b;

    public vc5(rvc rvcVar, byte b) {
        this.a = b;
        this.b = rvcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        rvc rvcVar = this.b;
        switch (b) {
            case 0:
                rvcVar.a((pd5) obj, (String) obj2);
                return;
            default:
                rvcVar.a((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
