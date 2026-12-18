package defpackage;
public final class s51 {
    public final Object a;
    public final String b;

    public s51(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final String a() {
        return "[" + this.b + ", " + v51.i(this.a.getClass()) + "]";
    }

    public final String toString() {
        return a();
    }
}
