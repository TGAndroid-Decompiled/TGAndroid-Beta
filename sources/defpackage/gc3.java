package defpackage;
public final class gc3 implements pc6 {
    public final byte a = 1;
    public final foc b;

    @Override
    public final void invoke(Object obj) {
        switch (this.a) {
            case 0:
                foc focVar = this.b;
                ((jk) obj).s(focVar);
                int i = focVar.a;
                return;
            default:
                ((vm8) obj).b(this.b);
                return;
        }
    }

    public gc3(foc focVar) {
        this.b = focVar;
    }
}
