package defpackage;
public final class p6f implements d8f {
    public final byte a;
    public final u6f b;

    public p6f(u6f u6fVar, byte b) {
        this.a = b;
        this.b = u6fVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        u6f u6fVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                u6fVar.dismiss();
                return;
            default:
                u6fVar.h2 = (String) obj;
                uaa uaaVar = u6fVar.o2;
                nm.r(uaaVar);
                nm.i3(uaaVar, 350L);
                return;
        }
    }
}
