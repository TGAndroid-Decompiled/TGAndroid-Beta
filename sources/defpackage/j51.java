package defpackage;
public final class j51 {
    public final Object a;
    public final String b;

    public j51(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final String a() {
        return "[" + this.b + ", " + m51.i(this.a.getClass()) + "]";
    }

    public final String toString() {
        return a();
    }
}
