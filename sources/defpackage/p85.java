package defpackage;
public final class p85 implements vpc {
    public final byte a;
    public final vpc b;

    public p85(vpc vpcVar, byte b) {
        this.a = b;
        this.b = vpcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        vpc vpcVar = this.b;
        switch (b) {
            case 0:
                vpcVar.a((j95) obj, (String) obj2);
                return;
            default:
                vpcVar.a((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
