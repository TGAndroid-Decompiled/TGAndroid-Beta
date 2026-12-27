package defpackage;
public final class j7e implements zb6, yb6 {
    public final String a;
    public final String b;
    public final jhe c;

    public j7e(jhe jheVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = jheVar;
    }

    @Override
    public final void a(String str) {
        a8e.z0(this.a, str, this.b, this.c);
    }

    @Override
    public final void n(Exception exc) {
        a8e.z0(this.a, "en", this.b, this.c);
    }
}
