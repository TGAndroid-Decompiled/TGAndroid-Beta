package defpackage;
public final class my2 {
    public final byte a;
    public final String b;

    public my2(int i) {
        this.a = i;
        this.b = null;
    }

    public my2(String str) {
        this.a = (byte) 1;
        this.b = str;
    }
}
