package defpackage;
public final class s41 {
    public final Object a;
    public final String b;

    public s41(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final String a() {
        return "[" + this.b + ", " + v41.i(this.a.getClass()) + "]";
    }

    public final String toString() {
        return a();
    }
}
