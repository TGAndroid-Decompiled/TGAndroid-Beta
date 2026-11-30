package defpackage;
public final class la3 implements e96 {
    public final byte a = 0;
    public final xic b;

    @Override
    public final void invoke(Object obj) {
        switch (this.a) {
            case 0:
                xic xicVar = this.b;
                ((uj) obj).s(xicVar);
                int i = xicVar.a;
                return;
            default:
                ((di8) obj).a(this.b);
                return;
        }
    }

    public la3(xic xicVar) {
        this.b = xicVar;
    }
}
