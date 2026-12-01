package defpackage;
public final class ib3 implements fb6 {
    public final byte a = 1;
    public final klc b;

    @Override
    public final void invoke(Object obj) {
        switch (this.a) {
            case 0:
                klc klcVar = this.b;
                ((uj) obj).s(klcVar);
                int i = klcVar.a;
                return;
            default:
                ((pk8) obj).a(this.b);
                return;
        }
    }

    public ib3(klc klcVar) {
        this.b = klcVar;
    }
}
