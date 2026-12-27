package defpackage;
public final class lv5 {
    public int a;
    public int b;
    public byte c;
    public boolean d;

    public final String toString() {
        return String.format("%s[version=%s, totalTagSize=%d]", lv5.class.getSimpleName(), Integer.valueOf(this.a), Integer.valueOf(this.b));
    }
}
