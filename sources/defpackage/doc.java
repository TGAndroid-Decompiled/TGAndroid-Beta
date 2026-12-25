package defpackage;
public final class doc implements ec6, dc6 {
    public final yoc a;
    public final qh7 b;
    public final u41 c;
    public final qt2 d;

    public doc(yoc yocVar, qh7 qh7Var, u41 u41Var, qt2 qt2Var) {
        this.a = yocVar;
        this.b = qh7Var;
        this.c = u41Var;
        this.d = qt2Var;
    }

    @Override
    public final void a(String str) {
        cn.g3(new web(this.a, this.b, str, this.c, this.d, (byte) 11));
    }

    @Override
    public final void j(Exception exc) {
        cn.g3(new bab(this.a, this.b, this.c, this.d, (byte) 19));
    }
}
