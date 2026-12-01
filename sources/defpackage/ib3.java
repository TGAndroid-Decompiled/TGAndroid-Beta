package defpackage;
public final class ib3 implements fb6 {
    public final byte a = 1;
    public final hlc b;

    @Override
    public final void invoke(Object obj) {
        switch (this.a) {
            case 0:
                hlc hlcVar = this.b;
                ((uj) obj).s(hlcVar);
                int i = hlcVar.a;
                return;
            default:
                ((nk8) obj).a(this.b);
                return;
        }
    }

    public ib3(hlc hlcVar) {
        this.b = hlcVar;
    }
}
