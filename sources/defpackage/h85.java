package defpackage;
public final class h85 implements vmc {
    public final byte a;
    public final vmc b;

    public h85(vmc vmcVar, byte b) {
        this.a = b;
        this.b = vmcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        vmc vmcVar = this.b;
        switch (b) {
            case 0:
                vmcVar.a((b95) obj, (String) obj2);
                return;
            default:
                vmcVar.a((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
