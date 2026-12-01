package defpackage;
public final class e41 {
    public final Object a;
    public final String b;

    public e41(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final String a() {
        return "[" + this.b + ", " + h41.i(this.a.getClass()) + "]";
    }

    public final String toString() {
        return a();
    }
}
