package defpackage;
public final class ioc implements ec6, dc6 {
    public final yoc a;
    public final qh7 b;
    public final long c;
    public final int d;

    public ioc(yoc yocVar, qh7 qh7Var, long j, int i) {
        this.a = yocVar;
        this.b = qh7Var;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void a(String str) {
        cn.g3(new eoc(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override
    public final void j(Exception exc) {
        cn.g3(new vk7(this.a, this.b, this.c, this.d, (byte) 20));
    }
}
