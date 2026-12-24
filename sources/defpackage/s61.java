package defpackage;
public final class s61 {
    public final Object a;
    public final String b;

    public s61(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final String a() {
        return "[" + this.b + ", " + v61.i(this.a.getClass()) + "]";
    }

    public final String toString() {
        return a();
    }
}
