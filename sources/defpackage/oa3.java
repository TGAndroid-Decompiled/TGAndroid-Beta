package defpackage;
public final class oa3 implements ha6 {
    public final byte a = 1;
    public final fkc b;

    @Override
    public final void invoke(Object obj) {
        switch (this.a) {
            case 0:
                fkc fkcVar = this.b;
                ((vj) obj).s(fkcVar);
                int i = fkcVar.a;
                return;
            default:
                ((lj8) obj).a(this.b);
                return;
        }
    }

    public oa3(fkc fkcVar) {
        this.b = fkcVar;
    }
}
