package defpackage;
public final class ee5 implements dyc {
    public final byte a;
    public final dyc b;

    public ee5(dyc dycVar, byte b) {
        this.a = b;
        this.b = dycVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        dyc dycVar = this.b;
        switch (b) {
            case 0:
                dycVar.a((ye5) obj, (String) obj2);
                return;
            default:
                dycVar.a((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
