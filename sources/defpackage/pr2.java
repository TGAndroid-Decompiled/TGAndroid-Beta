package defpackage;
public final class pr2 {
    public int a;
    public final int b;

    public pr2(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final String toString() {
        return "Entry{count=" + this.a + ", offset=" + this.b + '}';
    }
}
