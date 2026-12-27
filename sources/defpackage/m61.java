package defpackage;
public final class m61 {
    public final Object a;
    public final String b;

    public m61(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final String a() {
        return "[" + this.b + ", " + p61.i(this.a.getClass()) + "]";
    }

    public final String toString() {
        return a();
    }
}
