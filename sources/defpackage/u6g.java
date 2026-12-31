package defpackage;
public final class u6g implements yjf {
    public final byte a;
    public final v6g b;

    public u6g(v6g v6gVar, byte b) {
        this.a = b;
        this.b = v6gVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        v6g v6gVar = this.b;
        x6g x6gVar = (x6g) obj;
        switch (b) {
            case 0:
                v6gVar.l = null;
                v6gVar.i = true;
                edd eddVar = v6gVar.j;
                if (eddVar != null) {
                    x6g.o(eddVar);
                }
                v6gVar.j = x6gVar.c;
                v6gVar.c();
                return;
            default:
                v6gVar.l = null;
                v6gVar.i = true;
                edd eddVar2 = v6gVar.j;
                if (eddVar2 != null) {
                    x6g.o(eddVar2);
                }
                v6gVar.j = x6gVar.c;
                v6gVar.c();
                return;
        }
    }
}
