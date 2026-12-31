package defpackage;
public final class f75 implements rjf {
    public final byte a;
    public final rjf b;

    public f75(rjf rjfVar, byte b) {
        this.a = b;
        this.b = rjfVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        rjf rjfVar = this.b;
        switch (b) {
            case 0:
                rjfVar.a((v75) obj, (String) obj2);
                return;
            default:
                rjfVar.a((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
