package defpackage;
public final class m75 implements qkc {
    public final byte a;
    public final qkc b;

    public m75(qkc qkcVar, byte b) {
        this.a = b;
        this.b = qkcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        qkc qkcVar = this.b;
        switch (b) {
            case 0:
                qkcVar.a((g85) obj, (String) obj2);
                return;
            default:
                qkcVar.a((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
