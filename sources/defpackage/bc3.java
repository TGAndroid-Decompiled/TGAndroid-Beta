package defpackage;
public final class bc3 implements kc6 {
    public final byte a = 0;
    public final ync b;

    @Override
    public final void invoke(Object obj) {
        switch (this.a) {
            case 0:
                ync yncVar = this.b;
                ((dk) obj).s(yncVar);
                int i = yncVar.a;
                return;
            default:
                ((om8) obj).b(this.b);
                return;
        }
    }

    public bc3(ync yncVar) {
        this.b = yncVar;
    }
}
