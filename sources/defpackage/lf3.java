package defpackage;
public final class lf3 implements hl6 {
    public final byte a = 1;
    public final l3d b;

    @Override
    public final void invoke(Object obj) {
        switch (this.a) {
            case 0:
                l3d l3dVar = this.b;
                ((ql) obj).m(l3dVar);
                int i = l3dVar.a;
                return;
            default:
                ((cx8) obj).b(this.b);
                return;
        }
    }

    public lf3(l3d l3dVar) {
        this.b = l3dVar;
    }
}
