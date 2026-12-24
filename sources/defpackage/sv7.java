package defpackage;
public final class sv7 implements g66, f66 {
    public final pv0 a;

    public sv7(pv0 pv0Var) {
        this.a = pv0Var;
    }

    @Override
    public final void a(String str) {
        bm.g3(new im7(this.a, str, (byte) 20));
    }

    @Override
    public final void l(Exception exc) {
        bm.g3(new hb7(this.a, (byte) 21));
    }
}
