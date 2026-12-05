package defpackage;
public final class ud8 extends d6 {
    public final zd8 a;

    public ud8(zd8 zd8Var) {
        this.a = zd8Var;
    }

    @Override
    public final void b(int i) {
        if (i == -1) {
            this.a.dismiss();
        }
    }
}
