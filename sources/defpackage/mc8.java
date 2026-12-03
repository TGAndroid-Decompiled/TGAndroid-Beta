package defpackage;
public final class mc8 extends d6 {
    public final rc8 a;

    public mc8(rc8 rc8Var) {
        this.a = rc8Var;
    }

    @Override
    public final void b(int i) {
        if (i == -1) {
            this.a.dismiss();
        }
    }
}
