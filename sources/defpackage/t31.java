package defpackage;
public final class t31 {
    public final Object a;
    public final String b;

    public t31(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final String a() {
        return "[" + this.b + ", " + w31.i(this.a.getClass()) + "]";
    }

    public final String toString() {
        return a();
    }
}
