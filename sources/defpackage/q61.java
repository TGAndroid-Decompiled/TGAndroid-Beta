package defpackage;
public final class q61 {
    public final Object a;
    public final String b;

    public q61(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final String a() {
        return "[" + this.b + ", " + t61.i(this.a.getClass()) + "]";
    }

    public final String toString() {
        return a();
    }
}
